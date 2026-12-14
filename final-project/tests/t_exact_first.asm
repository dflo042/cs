# edge case. Getting exactly the yards to go is a first down. One short is not
.data
sp: .asciiz " "
nl: .asciiz "\n"
.text
        kickoff
        set  $t0, 9
        rush $t0              # 9 of 10 so 2nd and 1
        board $s1
        announce sp
        board $s2
        announce nl
        set  $t0, 1
        rush $t0              # exactly 1 so first down
        board $s1
        announce sp
        board $s2
        announce nl
        whistle
