# Branch Sums

Binary Trees 02 - Branch Sums · Level: Easy

```text
Given the root of a binary tree, return all the paths that go
from the root to a leaf, in any order. Each path is written with
the values of its nodes joined by "->". A leaf is a node with
no children.

Example 1:
  Input: root = [1,2,3,null,5]
  Output: ["1->2->5","1->3"]
  Explanation: the leaves are 5 and 3; there is one path to each.

Example 2:
  Input: root = [1]
  Output: ["1"]
  Explanation: the root on its own is already a leaf.

Constraints:
  The number of nodes is in the range [1, 100].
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
mvn -q -pl 11-binary-trees/02-branch-sums test
```

---

© PotentialX — https://potentialx.tech
