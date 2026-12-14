#!/bin/bash
# Runs every Gridiron test in MARS LE and compares the output with the expected file.
# usage from this tests folder   ./run_tests.sh /path/to/MARS-LE
# Gridiron.jar has to be in the MARS LE customlangs folder first (see the README).
MARS="${1:?give the path to the MARS-LE folder}"
HERE="$(cd "$(dirname "$0")" && pwd)"
cd "$MARS" || exit 1
javac -nowarn -cp . -d "$HERE/out" "$HERE/RunLang.java" 2>/dev/null
run(){ java -Djava.awt.headless=true -cp ".:$HERE/out" RunLang Gridiron nc 5000 "$1" 2>/dev/null; }
pass=0; fail=0
for exp in "$HERE"/expected/*.txt; do
    name="$(basename "$exp" .txt)"
    if [ "$name" = "drive_demo" ]; then src="$HERE/../drive_demo.asm"; else src="$HERE/$name.asm"; fi
    if [ "$(run "$src")" = "$(cat "$exp")" ]; then echo "PASS  $name"; pass=$((pass+1))
    else echo "FAIL  $name"; fail=$((fail+1)); fi
done
# t_pass uses random numbers so it has no fixed output.
# Run it 20 times and check the drive always ends with 0 or 6 points.
ok=1
for i in $(seq 20); do
    last="$(run "$HERE/t_pass.asm" | grep "Final whistle" | tail -1)"
    case "$last" in "Final whistle. Points 0"|"Final whistle. Points 6") ;; *) ok=0 ;; esac
done
if [ $ok = 1 ]; then echo "PASS  t_pass (20 random runs)"; pass=$((pass+1)); else echo "FAIL  t_pass"; fail=$((fail+1)); fi
echo "$pass passed and $fail failed"
