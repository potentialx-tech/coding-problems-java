# Find Nodes Distance K

Binary Trees 10 - Find Nodes Distance K · Level: Hard

```text
Given the root of a binary tree, a target node and an integer k,
return the values of all the nodes that are exactly k edges away
from the target, in any order. You may move down to the children
and also up to the parent.

Example 1:  root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
            ->  [7,4,1]
  7 and 4 are two levels below 5; you reach 1 by going up to 3
  and then down to its right.
Example 2:  root = [1], target = 1, k = 3  ->  []

Constraints:
  1 <= number of nodes <= 500
  0 <= Node.val <= 500, all unique
  target is a node of the tree
  0 <= k <= 1000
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
mvn -q -pl 11-binary-trees/10-find-nodes-distance-k test
```

---

© PotentialX — https://potentialx.tech
