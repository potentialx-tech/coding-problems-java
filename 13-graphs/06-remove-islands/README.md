# Remove Islands

Graphs 06 - Remove Islands · Level: Medium

```text
You are given an m x n board with the letters 'X' and 'O'. A region is
a group of 'O' cells connected horizontally or vertically. A region is
surrounded if none of its cells is on the border of the board. On the
same board, change every 'O' of the surrounded regions into 'X'.
You do not return anything.

Example 1:  board = [["X","X","X","X"],
                     ["X","O","O","X"],
                     ["X","X","O","X"],
                     ["X","O","X","X"]]
            ->  [["X","X","X","X"],
                 ["X","X","X","X"],
                 ["X","X","X","X"],
                 ["X","O","X","X"]]
  Explanation: the 'O' in the last row touches the border and stays.
  The three in the middle are surrounded and become 'X'.

Example 2:  board = [["X"]]  ->  [["X"]]

Constraints:
  m == board.length,  n == board[i].length
  1 <= m, n <= 200
  board[i][j] is 'X' or 'O'.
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
mvn -q -pl 13-graphs/06-remove-islands test
```

---

© PotentialX — https://potentialx.tech
