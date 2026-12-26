# Number of Islands

Graphs 04 - Number of Islands · Level: Medium

```text
You are given a map of characters, '1' (land) and '0' (water). An
island is a group of land cells joined up, down, left or right (not
diagonally), surrounded by water. Return the number of islands.

Example 1:  grid = ["11110","11010","11000","00000"]   ->  1
Example 2:  grid = ["11000","11000","00100","00011"]   ->  3
            (each string is one row of the grid)

Constraints:
  m == grid.length,  n == grid[i].length
  1 <= m, n <= 300
  grid[i][j] is '0' or '1'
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
mvn -q -pl 13-graphs/04-number-of-islands test
```

---

© PotentialX — https://potentialx.tech
