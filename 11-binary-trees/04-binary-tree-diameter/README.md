# Binary Tree Diameter

Binary Trees 04 - Binary Tree Diameter · Level: Medium

```text
Given the root of a binary tree, return the length of its diameter:
the longest path between any two nodes in the tree. This path may
or may not pass through the root. The length is measured in edges,
that is, in the connections between nodes.

Example 1:
  Input: root = [1,2,3,4,5]
  Output: 3
  Explanation: the path 4 -> 2 -> 1 -> 3 (or 5 -> 2 -> 1 -> 3) has
  3 edges.

Example 2:
  Input: root = [1,2]
  Output: 1

Constraints:
  The number of nodes is in the range [1, 10^4].
  -100 <= Node.val <= 100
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
mvn -q -pl 11-binary-trees/04-binary-tree-diameter test
```

---

© PotentialX — https://potentialx.tech
