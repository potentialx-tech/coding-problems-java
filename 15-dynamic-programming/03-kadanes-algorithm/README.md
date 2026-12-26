# Kadane's Algorithm

Dynamic Programming 03 - Kadane's Algorithm · Level: Medium

```text
Given an integer array nums, find the contiguous subarray (with at
least one element) that has the largest sum, and return that sum.

Example 1:  nums = [-2,1,-3,4,-1,2,1,-5,4]   ->  6
Example 2:  nums = [1]                       ->  1
Example 3:  nums = [5,4,-1,7,8]              ->  23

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
mvn -q -pl 15-dynamic-programming/03-kadanes-algorithm test
```

---

© PotentialX — https://potentialx.tech
