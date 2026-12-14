# Gridiron test results

I ran these 13 tests in MARS LE with `tests/run_tests.sh`. The expected result for each test was worked out by hand from the rules of the language and then compared with what MARS LE printed. All 13 passed.

| # | Test | Type | Input | Expected | Result |
|---|---|---|---|---|---|
| 1 | `drive_demo.asm` | normal | Loop that rushes for 7 yards until the drive ends | 11 carries and a first down every second play. Touchdown and extra point for 7 points | PASS |
| 2 | `t_downs.asm` | normal | Four rushes of 2 yards then one more rush | 8 yards is not enough so turnover on downs after the 4th play. The extra rush prints the no live drive message and $v0 is -1 | PASS |
| 3 | `t_kicks.asm` | normal and edge | Field goal from own 25. Then a rush for 45 and a field goal. Then a punt | 92 yard kick misses with $v0 6. 47 yard kick is good with $v0 5 and 3 points. Punt from the 25 lands at 65 with $v0 4 | PASS |
| 4 | `t_math.asm` | normal | Countdown loop with gaini and lead. Then gain and loss on 10 and 5. Then set with -8 | Prints 3 2 1 then 15 5 then -8 | PASS |
| 5 | `t_two_drives.asm` | normal | Touchdown and extra point on drive one. Field goal from the opp 25 on drive two | Points carry over between drives. 6 then 7 then 10 | PASS |
| 6 | `t_nodrive.asm` | edge | rush and punt and fg with no kickoff | Each one prints the no live drive message. $v0 is -1 and the ball and points stay 0 | PASS |
| 7 | `t_fg_edge.asm` | edge | Field goal from ball position 64 and then from 65 | 64 misses with $v0 6. 65 is exactly the opp 35 so it is good with $v0 5 | PASS |
| 8 | `t_punt_touchback.asm` | edge | Punt from ball position 65 | 65 + 40 is past the goal line so it is a touchback and $s0 is 80 | PASS |
| 9 | `t_goal_to_go.asm` | edge | Rush for 70 to the opp 5 then two rushes of 4 | First down is 1st and 5 and not 1st and 10. Second rush scores so points are 6 | PASS |
| 10 | `t_exact_first.asm` | edge | Rush for 9 on 1st and 10 then rush for 1 | 9 yards is one short so 2nd and 1. Then exactly 1 yard is a first down so 1st and 10 | PASS |
| 11 | `t_sack.asm` | edge | Rush for -8 and then rush for -30 from own 17 | First play makes it 2nd and 18 at the 17. Second play stops at the 1 and only counts the 16 yards really lost so 3rd and 34 | PASS |
| 12 | `t_big_number.asm` | edge | set with 32767 and -32768. Then gain and gaini on them | Prints 32767 -32768 -1 32768 | PASS |
| 13 | `t_pass.asm` | normal | Loop that throws 12 yard passes until the drive ends. pass is random so I ran it 20 times | Every run ends in a touchdown or a turnover on downs so the final points are always 6 or 0 | PASS (20 of 20 runs) |

## Actual output of each test

The expected output files are in `tests/expected/`. This is what MARS LE printed.

### 1. drive_demo.asm

```
Gridiron demo. One drive starting at my own 25
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 7. Now 2nd and 3
2nd and 3 at own 32 > rush for 7. First down at own 39
1st and 10 at own 39 > rush for 7. Now 2nd and 3
2nd and 3 at own 46 > rush for 7. First down at opp 47
1st and 10 at opp 47 > rush for 7. Now 2nd and 3
2nd and 3 at opp 40 > rush for 7. First down at opp 33
1st and 10 at opp 33 > rush for 7. Now 2nd and 3
2nd and 3 at opp 26 > rush for 7. First down at opp 19
1st and 10 at opp 19 > rush for 7. Now 2nd and 3
2nd and 3 at opp 12 > rush for 7. First down at opp 5
1st and 5 at opp 5 > rush for 7. TOUCHDOWN! Points 6
Extra point is good. Points 7
Points on the board 7
Final whistle. Points 7
```

### 2. t_downs.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 2. Now 2nd and 8
2nd and 8 at own 27 > rush for 2. Now 3rd and 6
3rd and 6 at own 29 > rush for 2. Now 4th and 4
4th and 4 at own 31 > rush for 2. Turnover on downs at own 33
No live drive. Call kickoff first.
-1Final whistle. Points 0
```

### 3. t_kicks.asm

```
Kickoff. Ball at own 25
92 yard field goal is no good
6
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 45. First down at opp 30
47 yard field goal is GOOD. Points 3
5 3
Kickoff. Ball at own 25
Punt. Other team takes over at opp 35
4 65
Final whistle. Points 3
```

### 4. t_math.asm

```
3 2 1 
15 5
-8
Final whistle. Points 0
```

### 5. t_two_drives.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 75. TOUCHDOWN! Points 6
Extra point is good. Points 7
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 50. First down at opp 25
42 yard field goal is GOOD. Points 10
10
Final whistle. Points 10
```

### 6. t_nodrive.asm

```
No live drive. Call kickoff first.
-1
No live drive. Call kickoff first.
No live drive. Call kickoff first.
0 0
Final whistle. Points 0
```

### 7. t_fg_edge.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 39. First down at opp 36
53 yard field goal is no good
6
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 40. First down at opp 35
52 yard field goal is GOOD. Points 3
5
Final whistle. Points 3
```

### 8. t_punt_touchback.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 40. First down at opp 35
Punt. Other team takes over at opp 20
80
Final whistle. Points 0
```

### 9. t_goal_to_go.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 70. First down at opp 5
5
1st and 5 at opp 5 > rush for 4. Now 2nd and 1
2nd and 1 at opp 1 > rush for 4. TOUCHDOWN! Points 6
6
Final whistle. Points 6
```

### 10. t_exact_first.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for 9. Now 2nd and 1
2 1
2nd and 1 at own 34 > rush for 1. First down at own 35
1 10
Final whistle. Points 0
```

### 11. t_sack.asm

```
Kickoff. Ball at own 25
1st and 10 at own 25 > rush for -8. Now 2nd and 18
17 18
2nd and 18 at own 17 > rush for -30. Now 3rd and 34
1 34
Final whistle. Points 0
```

### 12. t_big_number.asm

```
32767 -32768 -1 32768
Final whistle. Points 0
```

### 13. t_pass.asm

The output is different every time. This is one run.

```
Kickoff. Ball at own 25
1st and 10 at own 25 > pass complete for 12. First down at own 37
1st and 10 at own 37 > pass incomplete. Now 2nd and 10
2nd and 10 at own 37 > pass incomplete. Now 3rd and 10
3rd and 10 at own 37 > pass complete for 12. First down at own 49
1st and 10 at own 49 > pass incomplete. Now 2nd and 10
2nd and 10 at own 49 > pass complete for 12. First down at opp 39
1st and 10 at opp 39 > pass complete for 12. First down at opp 27
1st and 10 at opp 27 > pass incomplete. Now 2nd and 10
2nd and 10 at opp 27 > pass complete for 12. First down at opp 15
1st and 10 at opp 15 > pass complete for 12. First down at opp 3
1st and 3 at opp 3 > pass incomplete. Now 2nd and 3
2nd and 3 at opp 3 > pass incomplete. Now 3rd and 3
3rd and 3 at opp 3 > pass complete for 12. TOUCHDOWN! Points 6
Final whistle. Points 6
```
