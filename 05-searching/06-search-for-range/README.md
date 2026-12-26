# Search For Range

Searching 06 - Search For Range · Level: Hard

```text
You are given an array of integers nums sorted in non-decreasing
order and an integer target. Return the first and the last position
where target appears. If it does not appear, return [-1, -1].
Your algorithm must run in O(log n).

Example 1:
  Input: nums = [5,7,7,8,8,10], target = 8
  Output: [3,4]
  Explanation: 8 appears at indexes 3 and 4.

Example 2:
  Input: nums = [5,7,7,8,8,10], target = 6
  Output: [-1,-1]
  Explanation: 6 does not appear.

Example 3:
  Input: nums = [], target = 0
  Output: [-1,-1]

Constraints:
  0 <= nums.length <= 10^5
  -10^9 <= nums[i] <= 10^9
  nums is sorted in non-decreasing order.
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
mvn -q -pl 05-searching/06-search-for-range test
```

---

© PotentialX — https://potentialx.tech
