# Count Inversions

Sorting 09 - Count Inversions · Level: Very Hard

```text
Given an integer array nums, count the pairs of positions (i, j)
with i < j where nums[i] is more than twice nums[j], that is,
nums[i] > 2 * nums[j].

Example 1:
  Input:  nums = [1,3,2,3,1]
  Output: 2
  Explanation: each 3 pairs with the 1 at the end.

Example 2:
  Input:  nums = [2,4,3,5,1]
  Output: 3
  Explanation: the 4, the 3 and the 5 pair with the 1 at the end.

Constraints:
  1 <= nums.length <= 5 * 10^4
  -2^31 <= nums[i] <= 2^31 - 1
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
mvn -q -pl 06-sorting/09-count-inversions test
```

---

© PotentialX — https://potentialx.tech
