# BST Traversal

Binary Search Trees 06 - BST Traversal · Level: Medium

```text
You are given the root of a binary tree. Return the values of its nodes
in inorder traversal: first the left subtree, then the node, and last
the right subtree.

Example 1:
  Input: root = [1,null,2,3]
  Output: [1,3,2]

Example 2:
  Input: root = []
  Output: []

Example 3:
  Input: root = [4,2,6,1,3,5,7]
  Output: [1,2,3,4,5,6,7]
  Explanation: it is a binary search tree, so its inorder comes out
  sorted.

Constraints:
  The number of nodes is in the range [0, 100].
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
mvn -q -pl 12-binary-search-trees/06-bst-traversal test
```

---

© PotentialX — https://potentialx.tech
