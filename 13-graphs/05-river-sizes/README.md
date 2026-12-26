# River Sizes

Graphs 05 - River Sizes · Level: Medium

```text
You are given an m x n binary grid. A 1 is land and a 0 is water.
An island is a group of ones connected horizontally or vertically,
and its area is the number of cells it has. Everything outside the
grid is water. Return the area of the largest island, or 0 if there is none.

Example 1:  grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],
                    [0,0,0,0,0,0,0,1,1,1,0,0,0],
                    [0,1,1,0,1,0,0,0,0,0,0,0,0],
                    [0,1,0,0,1,1,0,0,1,0,1,0,0],
                    [0,1,0,0,1,1,0,0,1,1,1,0,0],
                    [0,0,0,0,0,0,0,0,0,0,1,0,0],
                    [0,0,0,0,0,0,0,1,1,1,0,0,0],
                    [0,0,0,0,0,0,0,1,1,0,0,0,0]]  ->  6
Example 2:  grid = [[0,0,0,0,0,0,0,0]]  ->  0
Example 3:  grid = [[1,1,0],[1,0,0],[0,0,1]]  ->  3
  An island of 3 in the corner and another of 1 below; diagonals do not join.

Constraints:
  m == grid.length,  n == grid[i].length
  1 <= m, n <= 50
  grid[i][j] is 0 or 1.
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
mvn -q -pl 13-graphs/05-river-sizes test
```

---

© PotentialX — https://potentialx.tech
