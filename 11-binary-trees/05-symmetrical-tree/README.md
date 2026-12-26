# Symmetrical Tree

Binary Trees 05 - Symmetrical Tree · Level: Medium

```text
Given the root of a binary tree, return whether the tree is symmetric,
that is, whether its left side is an exact mirror image of its right
side, in both shape and values.

Example 1:
  Input: root = [1,2,2,3,4,4,3]
  Output: true
  Explanation: each side is the mirror of the other.

Example 2:
  Input: root = [1,2,2,null,3,null,3]
  Output: false
  Explanation: both 3s hang on the right; in a mirror, one of
  them would be on the left.

Constraints:
  The number of nodes is in the range [1, 1000].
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
mvn -q -pl 11-binary-trees/05-symmetrical-tree test
```

---

© PotentialX — https://potentialx.tech
