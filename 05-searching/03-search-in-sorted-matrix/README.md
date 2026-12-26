# Search In Sorted Matrix

Searching 03 - Search In Sorted Matrix · Level: Medium

```text
You are given an m x n matrix of integers and an integer target.
Each row is sorted from left to right and each column is sorted
from top to bottom. Return true if target is in the matrix and
false if it is not.

Example 1:
  Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],
                   [10,13,14,17,24],[18,21,23,26,30]], target = 5
  Output: true
  Explanation: 5 is in row 1, column 1.

Example 2:
  Input: the same matrix, target = 20
  Output: false
  Explanation: 20 does not appear in the matrix.

Constraints:
  m == matrix.length
  n == matrix[i].length
  1 <= n, m <= 300
  -10^9 <= matrix[i][j] <= 10^9
  Rows and columns are in ascending order.
  -10^9 <= target <= 10^9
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
mvn -q -pl 05-searching/03-search-in-sorted-matrix test
```

---

© PotentialX — https://potentialx.tech
