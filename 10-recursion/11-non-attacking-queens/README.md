# Non-Attacking Queens

Recursion 11 - Non-Attacking Queens · Level: Very Hard

```text
Given n, count the number of ways to place n queens on an n x n
chessboard so that no queen attacks another. Two queens attack
each other if they share a row, a column or a diagonal.

Example 1:  n = 4  ->  2
  By row, the queens go in columns [1, 3, 0, 2] or [2, 0, 3, 1].
Example 2:  n = 1  ->  1
Example 3:  n = 8  ->  92

Constraints:
  1 <= n <= 9
```

## Files

- [`Solution.java`](Solution.java)
- [`SolutionTest.java`](SolutionTest.java)

## How to run

```bash
# the main from the video
javac -d out Solution.java
java -cp out Solution

# the tests (from the repo root)
mvn -q -pl 10-recursion/11-non-attacking-queens test
```

---

© PotentialX — https://potentialx.tech
