# Find Closest Value In BST

Binary Search Trees 01 - Find Closest Value In BST · Level: Easy

```text
You are given the root of a binary search tree and a target number,
which can have decimals. Return the value in the tree that is closest
to target. If two values are equally close, return the smaller one.

Example 1:
  Input: root = [4,2,5,1,3], target = 3.714286
  Output: 4

Example 2:
  Input: root = [1], target = 4.428571
  Output: 1

Example 3:
  Input: root = [4,2,5,1,3], target = 3.5
  Output: 3
  Explanation: 3 and 4 are both 0.5 away; the smaller one wins.

Constraints:
  The number of nodes is in the range [1, 10^4].
  0 <= Node.val <= 10^9
  -10^9 <= target <= 10^9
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
mvn -q -pl 12-binary-search-trees/01-find-closest-value-in-bst test
```

---

© PotentialX — https://potentialx.tech
