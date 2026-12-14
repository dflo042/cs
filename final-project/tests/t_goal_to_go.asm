# edge case. A first down inside the 10 should be 1st and goal not 1st and 10
.data
nl: .asciiz "\n"
.text
        kickoff
        set  $t0, 70          # 25 + 70 = 95 so 5 yards to the end zone
        rush $t0
        board $s2
        announce nl
        set  $t0, 4
        rush $t0              # 2nd and 1 at the 1
        rush $t0              # touchdown
        board $s3
        announce nl
        whistle
