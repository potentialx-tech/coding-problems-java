# Find Successor

Binary Trees 08 - Find Successor · Level: Medium

```text
You are given a node in a binary search tree. You do not have the root,
but every node knows its parent as well as its two children. Return the
inorder successor of that node: the one that comes right after it in an
inorder traversal. If it has no successor, return null.

Example 1:
  Input: tree = [2,1,3], node = 1
  Output: 2
  Explanation: the inorder is 1, 2, 3; after 1 comes 2.

Example 2:
  Input: tree = [5,3,6,2,4,null,null,1], node = 6
  Output: null
  Explanation: 6 is the last node in the inorder.

Example 3:
  Input: tree = [5,3,6,2,4,null,null,1], node = 4
  Output: 5
  Explanation: 4 has no right child; we have to climb up to 5.

Constraints:
  The number of nodes is in the range [1, 10^4].
  -10^5 <= Node.val <= 10^5
  All values are unique.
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
mvn -q -pl 11-binary-trees/08-find-successor test
```

---

© PotentialX — https://potentialx.tech
