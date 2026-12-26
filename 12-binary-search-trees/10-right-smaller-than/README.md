# Right Smaller Than

Binary Search Trees 10 - Right Smaller Than · Level: Very Hard

```text
Given an integer array nums, return a list counts where
counts[i] is how many elements to the right of nums[i] are
strictly smaller than nums[i].

Example 1:
  Input: nums = [5,2,6,1]
  Output: [2,1,1,0]
  Explanation: to the right of 5 there are two smaller values (2
  and 1); to the right of 2, one (1); to the right of 6, one (1);
  to the right of 1, none.

Example 2:
  Input: nums = [-1]
  Output: [0]

Example 3:
  Input: nums = [-1,-1]
  Output: [0,0]

Constraints:
  1 <= nums.length <= 10^5
  -10^4 <= nums[i] <= 10^4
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
mvn -q -pl 12-binary-search-trees/10-right-smaller-than test
```

---

© PotentialX — https://potentialx.tech
