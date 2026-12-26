# Validate BST

Binary Search Trees 02 - Validate BST · Level: Medium

```text
Given the root of a binary tree, decide whether it is a valid binary
search tree: at every node, everything below on the left is strictly
smaller and everything below on the right is strictly greater, and
this also holds inside every one of its subtrees.

Example 1:  root = [2,1,3]                 ->  true
Example 2:  root = [5,1,4,null,null,3,6]   ->  false

Constraints:
  The number of nodes is in the range [1, 10^4]
  -2^31 <= Node.val <= 2^31 - 1
```

## Files

- [`Solution.java`](Solution.java)
- [`SolutionTest.java`](SolutionTest.java)
- [`TreeNode.java`](TreeNode.java)

## How to run

```bash
# the main from the video
javac -d out Solution.java TreeNode.java
java -cp out Solution

# the tests (from the repo root)
mvn -q -pl 12-binary-search-trees/02-validate-bst test
```

---

© PotentialX — https://potentialx.tech
