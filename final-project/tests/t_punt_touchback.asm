# edge case. A punt that would reach the end zone is a touchback at the opp 20
.data
nl: .asciiz "\n"
.text
        kickoff
        set  $t0, 40          # ball to 65. 65 + 40 is past 100
        rush $t0
        punt
        board $s0
        announce nl
        whistle
