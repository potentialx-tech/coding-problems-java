# Four Number Sum

Arrays 09 - Four Number Sum · Level: Hard

```text
Given an integer array nums and an integer target, return all the
distinct quadruplets [nums[a], nums[b], nums[c], nums[d]] such that
a, b, c and d are different indices and their sum equals target.
The answer must not repeat quadruplets, and it may be in any order.

Example 1:  nums = [1,0,-1,0,-2,2], target = 0
            ->  [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
Example 2:  nums = [2,2,2,2,2], target = 8  ->  [[2,2,2,2]]

Constraints:
  1 <= nums.length <= 200
  -10^9 <= nums[i] <= 10^9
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
mvn -q -pl 03-arrays/09-four-number-sum test
```

---

© PotentialX — https://potentialx.tech
