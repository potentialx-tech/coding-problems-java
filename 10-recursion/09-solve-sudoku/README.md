# Solve Sudoku

Recursion 09 - Solve Sudoku · Level: Hard

```text
You get a 9 x 9 sudoku that is only partly filled in, where 0 marks an
empty cell. Fill every empty cell with a digit from 1 to 9 so that each
row, each column and each of the nine 3 x 3 boxes contains every digit
exactly once. Return the solved board.

Example 1:
  board = [[5,3,0,0,7,0,0,0,0],      ->  [[5,3,4,6,7,8,9,1,2],
           [6,0,0,1,9,5,0,0,0],           [6,7,2,1,9,5,3,4,8],
           [0,9,8,0,0,0,0,6,0],           [1,9,8,3,4,2,5,6,7],
           [8,0,0,0,6,0,0,0,3],           [8,5,9,7,6,1,4,2,3],
           [4,0,0,8,0,3,0,0,1],           [4,2,6,8,5,3,7,9,1],
           [7,0,0,0,2,0,0,0,6],           [7,1,3,9,2,4,8,5,6],
           [0,6,0,0,0,0,2,8,0],           [9,6,1,5,3,7,2,8,4],
           [0,0,0,4,1,9,0,0,5],           [2,8,7,4,1,9,6,3,5],
           [0,0,0,0,8,0,0,7,9]]           [3,4,5,2,8,6,1,7,9]]
Example 2:
  board = [[0,0,3,0,2,0,6,0,0],      ->  row 1: [4,8,3,9,2,1,6,5,7]
           [9,0,0,3,0,5,0,0,1],
           [0,0,1,8,0,6,4,0,0],
           [0,0,8,1,0,2,9,0,0],
           [7,0,0,0,0,0,0,0,8],
           [0,0,6,7,0,8,2,0,0],
           [0,0,2,6,0,9,5,0,0],
           [8,0,0,2,0,3,0,0,9],
           [0,0,5,0,1,0,3,0,0]]

Constraints:
  board is 9 x 9 and every cell holds a digit from 0 to 9.
  The sudoku has exactly one solution.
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
mvn -q -pl 10-recursion/09-solve-sudoku test
```

---

© PotentialX — https://potentialx.tech
