# Minimum Passes Of Matrix

Graphs 02 - Minimum Passes Of Matrix · Level: Medium

```text
You are given an m x n grid where each cell is:
  0: empty,  1: fresh orange,  2: rotten orange.
Every minute, any fresh orange that touches a rotten one above,
below, left or right also becomes rotten. Return the number of minutes
that pass until no fresh orange is left, or -1 if that is impossible.

Example 1:  grid = [[2,1,1],[1,1,0],[0,1,1]]  ->  4
  Explanation: the rotten corner orange needs 4 minutes to
  reach the one in the bottom right.

Example 2:  grid = [[2,1,1],[0,1,1],[1,0,1]]  ->  -1
  Explanation: the orange in the bottom left touches no one.

Example 3:  grid = [[0,2]]  ->  0
  Explanation: there are no fresh oranges from the start.

Constraints:
  m == grid.length,  n == grid[i].length
  1 <= m, n <= 10
  grid[i][j] is 0, 1 or 2.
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
mvn -q -pl 13-graphs/02-minimum-passes-of-matrix test
```

---

© PotentialX — https://potentialx.tech
