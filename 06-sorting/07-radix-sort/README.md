# Radix Sort

Sorting 07 - Radix Sort · Level: Hard

```text
You get an array of non-negative integers nums. If you sorted it,
what would be the biggest difference between two numbers that end
up next to each other? Return it. If the array has fewer than two
numbers, return 0. Time and extra memory must be linear.

Example 1:
  Input:  nums = [3,6,9,1]
  Output: 3
  Explanation: sorted it is [1,3,6,9]; the differences are 2, 3 and 3.

Example 2:
  Input:  nums = [10]
  Output: 0
  Explanation: with a single number there are no neighbors.

Constraints:
  1 <= nums.length <= 10^5
  0 <= nums[i] <= 10^9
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
mvn -q -pl 06-sorting/07-radix-sort test
```

---

© PotentialX — https://potentialx.tech
