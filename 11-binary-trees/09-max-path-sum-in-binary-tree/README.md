# Max Path Sum In Binary Tree

Binary Trees 09 - Max Path Sum In Binary Tree · Level: Hard

```text
A path in a binary tree is a sequence of nodes where each pair of
adjacent nodes is joined by an edge, and no node appears more than once.
The path has at least one node and does not need to go through the root.
Given the root of the tree, return the largest sum a path can have.

Example 1:
  Input: root = [1,2,3]
  Output: 6
  Explanation: the path 2 -> 1 -> 3 has a sum of 6.

Example 2:
  Input: root = [-10,9,20,null,null,15,7]
  Output: 42
  Explanation: the path 15 -> 20 -> 7 has a sum of 42.

Constraints:
  The number of nodes is in the range [1, 3 * 10^4].
  -1000 <= Node.val <= 1000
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
mvn -q -pl 11-binary-trees/09-max-path-sum-in-binary-tree test
```

---

© PotentialX — https://potentialx.tech
