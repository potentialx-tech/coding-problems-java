# Spiral Traverse

Arrays 06 - Spiral Traverse · Level: Medium

```text
Given a matrix with m rows and n columns, return all of its
elements in spiral order: start at the top left corner, move
right, go down, move back to the left, go up, and repeat
toward the center.

Example 1:  matrix = [[1,2,3],[4,5,6],[7,8,9]]
            ->  [1,2,3,6,9,8,7,4,5]
Example 2:  matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
            ->  [1,2,3,4,8,12,11,10,9,5,6,7]

Constraints:
  m == matrix.length,  n == matrix[i].length
  1 <= m, n <= 10
  -100 <= matrix[i][j] <= 100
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
mvn -q -pl 03-arrays/06-spiral-traverse test
```

---

© PotentialX — https://potentialx.tech
