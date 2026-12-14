# edge case. Negative yards. To go gets bigger and the ball can not go behind the 1
.data
sp: .asciiz " "
nl: .asciiz "\n"
.text
        kickoff
        set  $t0, -8
        rush $t0              # 2nd and 18 at own 17
        board $s0
        announce sp
        board $s2
        announce nl
        set  $t0, -30
        rush $t0              # only 16 yards are really lost so 3rd and 34 at the 1
        board $s0
        announce sp
        board $s2
        announce nl
        whistle
