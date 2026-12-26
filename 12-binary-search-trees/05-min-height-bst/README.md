# Min Height BST

Binary Search Trees 05 - Min Height BST · Level: Medium

```text
You are given an integer array sorted in increasing order, with no
duplicates. Turn it into a height-balanced binary search tree: at
every node, the heights of its two sides differ by at most 1.
Return the root. More than one answer may be valid.

Example 1:
  Input: nums = [-10,-3,0,5,9]
  Output: [0,-10,5,null,-3,null,9]
  Explanation: [0,-3,9,-10,null,5] is also valid.

Example 2:
  Input: nums = [1,3]
  Output: [1,null,3]
  Explanation: [3,1] is also valid.

Constraints:
  1 <= nums.length <= 10^4
  -10^4 <= nums[i] <= 10^4
  nums is sorted in strictly increasing order.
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
mvn -q -pl 12-binary-search-trees/05-min-height-bst test
```

---

© PotentialX — https://potentialx.tech
