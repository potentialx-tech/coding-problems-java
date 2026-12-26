# Binary Search

Searching 01 - Binary Search · Level: Easy

```text
Given an array of integers nums, sorted in ascending order with no
duplicates, and an integer target, return the index where target is,
or -1 if it is not there. Your algorithm must run in O(log n).

Example 1:
  Input: nums = [-1,0,3,5,9,12], target = 9
  Output: 4
  Explanation: 9 is at index 4.

Example 2:
  Input: nums = [-1,0,3,5,9,12], target = 2
  Output: -1
  Explanation: 2 does not appear in nums.

Constraints:
  1 <= nums.length <= 10^4
  -10^4 < nums[i], target < 10^4
  All the values of nums are distinct.
  nums is sorted in ascending order.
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
mvn -q -pl 05-searching/01-binary-search test
```

---

© PotentialX — https://potentialx.tech
