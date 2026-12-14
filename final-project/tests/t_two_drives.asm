# normal case. Points carry over between drives. Touchdown and extra point then a field goal
.data
nl: .asciiz "\n"
.text
        kickoff
        set  $t0, 75
        rush $t0              # touchdown on one play
        pat
        kickoff
        set  $t0, 50
        rush $t0              # ball to opp 25
        fg                    # 42 yards
        board $s3
        announce nl
        whistle
