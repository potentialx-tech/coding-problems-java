# Permutations

Recursion 05 - Permutations · Level: Medium

```text
Given an array nums of distinct integers, return all of its
permutations: every way to order its elements. The order of the
answer does not matter.

Example 1:  nums = [1, 2, 3]
  ->  [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
  3 * 2 * 1 = 6 permutations.
Example 2:  nums = [0, 1]  ->  [[0,1], [1,0]]
Example 3:  nums = [1]  ->  [[1]]

Constraints:
  1 <= nums.length <= 6
  -10 <= nums[i] <= 10
  All the integers of nums are distinct.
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
mvn -q -pl 10-recursion/05-permutations test
```

---

© PotentialX — https://potentialx.tech
