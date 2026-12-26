# Two Number Sum

Arrays 01 - Two Number Sum · Level: Easy

```text
Given an integer array nums and an integer target, find the two
numbers whose sum equals target and return their indices. Exactly
one valid pair exists, and the same element may not be used twice.

Example 1:  nums = [2,7,11,15], target = 9   ->  [0,1]
Example 2:  nums = [3,2,4], target = 6       ->  [1,2]
Example 3:  nums = [3,3], target = 6         ->  [0,1]

Constraints:
  2 <= nums.length <= 10^4
  -10^9 <= nums[i] <= 10^9,  -10^9 <= target <= 10^9
  Only one valid answer exists.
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
mvn -q -pl 03-arrays/01-two-number-sum test
```

---

© PotentialX — https://potentialx.tech
