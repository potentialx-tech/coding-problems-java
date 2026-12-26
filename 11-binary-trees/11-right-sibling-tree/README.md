# Right Sibling Tree

Binary Trees 11 - Right Sibling Tree · Level: Very Hard

```text
You are given a perfect binary tree: all leaves are on the same
level and every internal node has two children. Besides left and
right, each node has a next pointer, which starts as null. Make the
next of each node point to the node on its right on the same level.
If there is none, next stays null.

Example 1:
  Input: root = [1,2,3,4,5,6,7]
  Output: [1,#,2,3,#,4,5,6,7,#]
  Explanation: the output walks each level following next; # marks
  the end of a level.

Example 2:
  Input: root = []
  Output: []

Constraints:
  The number of nodes is in the range [0, 2^12 - 1].
  -1000 <= Node.val <= 1000

Follow-up: use only constant extra space.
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
mvn -q -pl 11-binary-trees/11-right-sibling-tree test
```

---

© PotentialX — https://potentialx.tech
