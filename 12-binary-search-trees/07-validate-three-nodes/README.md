# Validate Three Nodes

Binary Search Trees 07 - Validate Three Nodes · Level: Hard

```text
Given a binary search tree and two of its nodes, p and q, return
their lowest common ancestor: the deepest node that has both p and
q in its subtree. A node counts as an ancestor of itself.

Example 1:
  Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
  Output: 6

Example 2:
  Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
  Output: 2
  Explanation: 2 is an ancestor of 4 and also of itself.

Example 3:
  Input: root = [2,1], p = 2, q = 1
  Output: 2

Constraints:
  The number of nodes is in the range [2, 10^5].
  -10^9 <= Node.val <= 10^9
  All values are unique.
  p != q, and both are in the tree.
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
mvn -q -pl 12-binary-search-trees/07-validate-three-nodes test
```

---

© PotentialX — https://potentialx.tech
