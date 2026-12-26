# BST Construction

Binary Search Trees 03 - BST Construction · Level: Medium

```text
Given the root of a binary search tree and a value key, delete
the node with that value, if it exists, and return the root of
the resulting tree, which must still be a binary search tree.

Example 1:
  Input: root = [5,3,6,2,4,null,7], key = 3
  Output: [5,4,6,2,null,null,7]
  Explanation: 3 has two children; its spot goes to 4, the next
  value in order. [5,2,6,null,4,null,7] is also valid.

Example 2:
  Input: root = [5,3,6,2,4,null,7], key = 0
  Output: [5,3,6,2,4,null,7]
  Explanation: 0 is not in the tree.

Example 3:
  Input: root = [], key = 0
  Output: []

Constraints:
  The number of nodes is in the range [0, 10^4].
  -10^5 <= Node.val <= 10^5
  All values are unique.
  -10^5 <= key <= 10^5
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
mvn -q -pl 12-binary-search-trees/03-bst-construction test
```

---

© PotentialX — https://potentialx.tech
