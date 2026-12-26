# Height Balanced Binary Tree

Binary Trees 06 - Height Balanced Binary Tree · Level: Medium

```text
You are given the root of a binary tree. Determine whether it is
height-balanced: at every node, the height of its left subtree and
the height of its right subtree differ by at most 1.

Example 1:
  Input: root = [3,9,20,null,null,15,7]
  Output: true

Example 2:
  Input: root = [1,2,2,3,3,null,null,4,4]
  Output: false
  Explanation: at the root, the left side has height 3 and the right 1.

Example 3:
  Input: root = []
  Output: true
  Explanation: an empty tree is balanced.

Constraints:
  The number of nodes is in the range [0, 5000].
  -10^4 <= Node.val <= 10^4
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
mvn -q -pl 11-binary-trees/06-height-balanced-binary-tree test
```

---

© PotentialX — https://potentialx.tech
