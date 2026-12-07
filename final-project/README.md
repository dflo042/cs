# Final Project: Gridiron

Gridiron is my custom assembly language for MARS LE. It is football themed. A program is a drive and the language keeps track of the ball, the down and distance and the score.

## Running it

1. Get MARS LE from https://github.com/johnaedelman/MARS-LE
2. Copy `Gridiron.java` into `mars/mips/instructions/customlangs/`
3. From the MARS LE folder run `java -jar BuildCustomLang.jar Gridiron` (close MARS first)
4. Open `Mars.jar`, then Tools -> Language Switcher -> Gridiron
5. Open `drive_demo.asm`, assemble and run

`Gridiron.jar` is the already built language if you just want to drop it into the customlangs folder.

## Files

- `Gridiron.java` - the language, 16 instructions
- `drive_demo.asm` - demo program that runs one drive in a loop
- `tests/` - small test programs and `RunLang.java`, a helper I used to run a custom language from the command line
- `Final_Project_1_Gridiron_Dylan_Flores.pdf` - concept and specification write up
