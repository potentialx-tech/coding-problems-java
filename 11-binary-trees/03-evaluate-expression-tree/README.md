# Evaluate Expression Tree

Binary Trees 03 - Evaluate Expression Tree · Level: Easy

```text
You are given the root of a full binary tree (every node has zero
or two children) that represents a logical expression:
  - A leaf is 0 (false) or 1 (true).
  - An inner node is 2 (OR) or 3 (AND) and applies that operation
    to the results of its two children.
Return the result of evaluating the root.

Example 1:
  Input: root = [2,1,3,null,null,0,1]
  Output: true
  Explanation: the AND gives false AND true = false; then the OR
  gives true OR false = true.

Example 2:
  Input: root = [0]
  Output: false
  Explanation: the root is a leaf with the value false.

Constraints:
  The number of nodes is in the range [1, 1000].
  0 <= Node.val <= 3
  Every node has 0 or 2 children.
  Leaves are 0 or 1; inner nodes are 2 or 3.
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
mvn -q -pl 11-binary-trees/03-evaluate-expression-tree test
```

---

© PotentialX — https://potentialx.tech
