# Boggle Board

Graphs 07 - Boggle Board · Level: Hard

```text
You are given an m x n board of letters and a list of words. Return
every word from the list that can be formed on the board.
A word is built from letters in neighboring cells, horizontally or
vertically, and the same cell is not used twice within one word.
The answer can be in any order.

Example 1:  board = [["o","a","a","n"],
                     ["e","t","a","e"],
                     ["i","h","k","r"],
                     ["i","f","l","v"]]
            words = ["oath","pea","eat","rain"]
            ->  ["eat","oath"]
  Explanation: "pea" and "rain" cannot be built from neighboring cells.

Example 2:  board = [["a","b"],["c","d"]],  words = ["abcb"]  ->  []
  Explanation: it would need the same "b" twice.

Constraints:
  m == board.length,  n == board[i].length
  1 <= m, n <= 12
  board[i][j] is a lowercase letter.
  1 <= words.length <= 3 * 10^4
  1 <= words[i].length <= 10
  words[i] has only lowercase letters and all of them are distinct.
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
mvn -q -pl 13-graphs/07-boggle-board test
```

---

© PotentialX — https://potentialx.tech
