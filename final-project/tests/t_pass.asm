# throw 12 yard passes until the drive ends one way or another
.text
        kickoff
        set  $t0, 12
        set  $t1, 2
        set  $t2, 3
loop:
        pass $t0
        tied $v0, $t1, done
        tied $v0, $t2, done
        drive loop
done:
        whistle
