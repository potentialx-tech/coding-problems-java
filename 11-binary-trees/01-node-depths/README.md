# Node Depths

Binary Trees 01 - Node Depths · Level: Easy

```text
Given the root of a binary tree, return its maximum depth: the
number of nodes on the longest path from the root down to the
farthest leaf. An empty tree has a depth of zero.

Example 1:  root = [3,9,20,null,null,15,7]   ->  3
Example 2:  root = [1,null,2]                ->  2

Constraints:
  The number of nodes is in the range [0, 10^4]
  -100 <= Node.val <= 100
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
mvn -q -pl 11-binary-trees/01-node-depths test
```

---

© PotentialX — https://potentialx.tech
