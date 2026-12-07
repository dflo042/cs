# drive_demo.asm
# Gridiron prototype demo - Dylan Flores, CS 240
# Open in MARS LE then Tools > Language Switcher > Gridiron
#
# Runs one drive. Keeps handing the ball off for 7 yards
# until the offense scores or turns it over.

.data
intro:  .asciiz "Gridiron demo. One drive starting at my own 25\n"
total:  .asciiz "Points on the board "
nl:     .asciiz "\n"

.text
        announce intro
        kickoff                  # ball on own 25 and 1st and 10

        set   $t0, 7             # yards on every carry
        set   $t1, 2             # result code for a touchdown
        set   $t2, 3             # result code for a turnover on downs

loop:
        rush  $t0                # run the play. Result code lands in $v0
        tied  $v0, $t1, scored   # touchdown so go kick the extra point
        tied  $v0, $t2, over     # turnover so the drive is done
        drive loop               # anything else and we snap it again

scored:
        pat

over:
        announce total
        board $s3
        announce nl
        whistle
