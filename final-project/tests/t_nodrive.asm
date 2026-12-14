# edge case. Football plays with no kickoff should not change anything
.data
sp: .asciiz " "
nl: .asciiz "\n"
.text
        set  $t0, 5
        rush $t0
        board $v0
        announce nl
        punt
        fg
        board $s0
        announce sp
        board $s3
        announce nl
        whistle
