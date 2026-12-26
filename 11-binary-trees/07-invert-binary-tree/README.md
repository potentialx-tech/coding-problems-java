# Invert Binary Tree

Binary Trees 07 - Invert Binary Tree · Level: Medium

```text
Given the root of a binary tree, invert the tree, that is, turn it
into its mirror image: at every node, the left child moves to the
right and the right child moves to the left. Return its root.

Example 1:
  Input: root = [4,2,7,1,3,6,9]
  Output: [4,7,2,9,6,3,1]

Example 2:
  Input: root = [2,1,3]
  Output: [2,3,1]

Example 3:
  Input: root = []
  Output: []

Constraints:
  The number of nodes in the tree is in the range [0, 100].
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
mvn -q -pl 11-binary-trees/07-invert-binary-tree test
```

---

© PotentialX — https://potentialx.tech
