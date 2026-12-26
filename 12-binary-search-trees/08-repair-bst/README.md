# Repair BST

Binary Search Trees 08 - Repair BST · Level: Hard

```text
You are given the root of a binary search tree in which the values of
exactly two nodes were swapped by mistake. Recover the tree without
changing its structure: just put those two values back in place.

Example 1:
  Input: root = [1,3,null,null,2]
  Output: [3,1,null,null,2]
  Explanation: 3 sits to the left of 1, which is not allowed;
  after swapping 1 and 3, the tree is valid.

Example 2:
  Input: root = [3,1,4,null,null,2]
  Output: [2,1,4,null,null,3]
  Explanation: 2 sits to the right of 3, which is not allowed;
  after swapping 2 and 3, the tree is valid.

Constraints:
  The number of nodes in the tree is in the range [2, 1000].
  -2^31 <= Node.val <= 2^31 - 1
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
mvn -q -pl 12-binary-search-trees/08-repair-bst test
```

---

© PotentialX — https://potentialx.tech
