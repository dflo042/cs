# missed field goal from far. Then drive closer and make one. Then punt
.data
sp: .asciiz " "
nl: .asciiz "\n"
.text
        kickoff
        fg
        board $v0
        announce nl
        kickoff
        set  $t0, 45
        rush $t0
        fg
        board $v0
        announce sp
        board $s3
        announce nl
        kickoff
        punt
        board $v0
        announce sp
        board $s0
        announce nl
        whistle
