# Final Project: Gridiron

Gridiron is my custom assembly language for MARS LE (CS 240 final project, Route 1). It is football themed. A program is a drive and the language keeps track of the ball, the down and distance and the score.

## How to run it

You need Java (JDK) and MARS LE.

1. Get MARS LE from https://github.com/johnaedelman/MARS-LE
2. Copy `Gridiron.java` into `mars/mips/instructions/customlangs/` in the MARS LE folder
3. Close MARS if it is open. From the MARS LE folder run `java -jar BuildCustomLang.jar Gridiron`
4. Open `Mars.jar`, then Tools -> Language Switcher -> Gridiron
5. Open `drive_demo.asm` (or any file in `tests/`), assemble and run. Output shows in the Run I/O box

`Gridiron.jar` is the already built language. You can skip steps 2 and 3 by dropping it into the customlangs folder.

## The two demo programs

- `drive_demo.asm` - a loop that hands the ball off for 7 yards until the drive ends. Expected: 11 carries, touchdown, extra point, 7 points
- `tests/t_kicks.asm` - a missed 92 yard field goal, a made 47 yard field goal and a punt. Expected: result codes 6, 5 and 4 and 3 points

## Drive registers

| Register | What it holds |
|---|---|
| `$s0` | Ball position 0 to 100. 0 is my goal line and 100 is the end zone I am driving at |
| `$s1` | Down 1 to 4. 0 means no live drive |
| `$s2` | Yards to go |
| `$s3` | My points |
| `$v0` | Result of the last play. 0 normal, 1 first down, 2 touchdown, 3 turnover on downs, 4 punt, 5 field goal good, 6 field goal missed, -1 no live drive |

## Instructions

| Instruction | What it does |
|---|---|
| `set $t1, imm` | Load a number into `$t1` |
| `gain $t1, $t2, $t3` | `$t1 = $t2 + $t3` |
| `gaini $t1, $t2, imm` | `$t1 = $t2 + imm` |
| `loss $t1, $t2, $t3` | `$t1 = $t2 - $t3` |
| `drive label` | Jump to the label |
| `tied $t1, $t2, label` | Branch if equal |
| `lead $t1, $t2, label` | Branch if `$t1` is greater than `$t2` |
| `announce label` | Print the string at the label |
| `board $t1` | Print the number in `$t1` |
| `kickoff` | Start a drive at my own 25, 1st and 10 |
| `rush $t1` | Run for `$t1` yards and update the down and distance |
| `pass $t1` | Throw for `$t1` yards. Complete 60 percent of the time |
| `punt` | Kick it 40 yards and end the drive |
| `fg` | Field goal. Good from the opp 35 or closer |
| `pat` | Extra point |
| `whistle` | Print the final score and end the program |

The encodings are in the report and in `Gridiron.java`.

## Tests

There are 13 tests covering normal and edge cases. The results are in [TEST_RESULTS.md](TEST_RESULTS.md).

To run them yourself from the command line (Mac or Linux, after Gridiron is built in MARS LE):

```
cd tests
./run_tests.sh /path/to/MARS-LE
```

It runs every test and compares the output with the files in `tests/expected/`.

## Files

- `Gridiron.java` - the language, 16 instructions
- `Gridiron.jar` - the built language
- `drive_demo.asm` - first demo program
- `tests/` - test programs, expected outputs, `run_tests.sh` and `RunLang.java` (a helper that runs a custom language from the command line)
- `TEST_RESULTS.md` - results of the 13 tests
- `Final_Project_2_Report_Gridiron_Dylan_Flores.pdf` - the final report
- `Final_Project_1_Gridiron_Dylan_Flores.pdf` - the Part I concept and specification
- Slides: https://docs.google.com/presentation/d/1lTaDM_1jvSsmaQ4Doe6o2jrgVRD4RSyEhp0mXHU2tug/edit

## Outside sources

- MARS LE by John Edelman, Jun Law and Dominic Dabish, and their setup video. My language extends their CustomAssembly class and I followed their example languages for the instruction format
- MARS by Pete Sanderson and Ken Vollmar
- I used Claude (an AI assistant) for help with the design, the Java code, the tests and the write ups
