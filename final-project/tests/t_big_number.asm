# edge case. set takes a 16 bit signed number. Check the biggest and smallest
.data
sp: .asciiz " "
nl: .asciiz "\n"
.text
        set   $t0, 32767
        set   $t1, -32768
        board $t0
        announce sp
        board $t1
        announce sp
        gain  $t2, $t0, $t1
        board $t2
        announce sp
        gaini $t3, $t0, 1
        board $t3
        announce nl
        whistle
