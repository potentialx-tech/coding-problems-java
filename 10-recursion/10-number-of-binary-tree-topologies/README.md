# Number Of Binary Tree Topologies

Recursion 10 - Number Of Binary Tree Topologies · Level: Very Hard

```text
Given an integer n, return how many different shapes a binary
tree with n nodes can have. Only the shape counts: where there is
a left child and where there is a right child, not the node values.
An empty tree, with n = 0, has exactly one shape.

Example 1:  n = 1  ->  1
Example 2:  n = 3  ->  5
  All left, all right, one on each side,
  and two zigzags (left-right and right-left).
Example 3:  n = 4  ->  14

Constraints:
  0 <= n <= 19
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
mvn -q -pl 10-recursion/10-number-of-binary-tree-topologies test
```

---

© PotentialX — https://potentialx.tech
