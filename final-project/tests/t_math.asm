# gain gaini loss lead tied. Counts 3 2 1 then prints 15 and 5
.data
sp: .asciiz " "
nl: .asciiz "\n"
.text
        set   $t0, 3
        set   $t1, 0
count:
        board $t0
        announce sp
        gaini $t0, $t0, -1
        lead  $t0, $t1, count
        announce nl
        set   $t2, 10
        set   $t3, 5
        gain  $t4, $t2, $t3
        loss  $t5, $t2, $t3
        board $t4
        announce sp
        board $t5
        announce nl
        set   $t6, -8
        board $t6
        announce nl
        whistle
