# edge case. The field goal line is the opp 35 which is ball position 65
# from 64 it should miss and from 65 it should be good
.data
nl: .asciiz "\n"
.text
        kickoff
        set  $t0, 39          # 25 + 39 = 64
        rush $t0
        fg
        board $v0
        announce nl
        kickoff
        set  $t0, 40          # 25 + 40 = 65
        rush $t0
        fg
        board $v0
        announce nl
        whistle
