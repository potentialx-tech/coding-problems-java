# Array Of Products

Arrays 07 - Array Of Products · Level: Medium

```text
Given an array nums, build an array answer where answer[i] is the
product of every element of nums other than nums[i]. Solve it
without using division and in O(n) time.

Example 1:  nums = [1,2,3,4]       ->  [24,12,8,6]
Example 2:  nums = [-1,1,0,-3,3]   ->  [0,0,9,0,0]

Constraints:
  2 <= nums.length <= 10^5
  -30 <= nums[i] <= 30
  Every product fits in a 32-bit integer.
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
mvn -q -pl 03-arrays/07-array-of-products test
```

---

© PotentialX — https://potentialx.tech
