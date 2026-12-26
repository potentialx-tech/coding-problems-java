# Find Kth Largest Value In BST

Binary Search Trees 04 - Find Kth Largest Value In BST · Level: Medium

```text
You are given the root of a binary search tree and an integer k.
Return the k-th smallest value in the tree, counting from 1.

Example 1:
  Input: root = [3,1,4,null,2], k = 1
  Output: 1

Example 2:
  Input: root = [5,3,6,2,4,null,null,1], k = 3
  Output: 3
  Explanation: in order, the values are 1, 2, 3, 4, 5, 6; the third
  one is 3.

Constraints:
  The number of nodes is n.
  1 <= k <= n <= 10^4
  0 <= Node.val <= 10^4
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
mvn -q -pl 12-binary-search-trees/04-find-kth-largest-value-in-bst test
```

---

© PotentialX — https://potentialx.tech
