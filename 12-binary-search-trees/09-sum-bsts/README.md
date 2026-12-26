# Sum BSTs

Binary Search Trees 09 - Sum BSTs · Level: Hard

```text
You are given the root of a binary tree. Among all of its subtrees that
are valid binary search trees, find the one with the largest sum of
values and return that sum. A subtree is a node with all of its
descendants. If every sum is negative, return 0, which is the sum of
an empty subtree.

Example 1:
  Input: root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]
  Output: 20
  Explanation: the subtree rooted at 3 is a BST and its sum is 20.

Example 2:
  Input: root = [4,3,null,1,2]
  Output: 2
  Explanation: the best BST is the single leaf 2.

Example 3:
  Input: root = [-4,-2,-5]
  Output: 0
  Explanation: all values are negative, so the empty subtree wins.

Constraints:
  The number of nodes is in the range [1, 4 * 10^4].
  -4 * 10^4 <= Node.val <= 4 * 10^4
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
mvn -q -pl 12-binary-search-trees/09-sum-bsts test
```

---

© PotentialX — https://potentialx.tech
