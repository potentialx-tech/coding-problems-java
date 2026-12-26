# Top K Frequent Elements

Heaps 02 - Top K Frequent Elements · Level: Medium

```text
Given an array of integers nums and an integer k, return the k values
that appear the most times. You may return them in any order. The
answer is guaranteed to be unique.

Example 1:  nums = [1,1,1,2,2,3], k = 2   ->  [1,2]
Example 2:  nums = [1], k = 1             ->  [1]

Constraints:
  1 <= nums.length <= 10^5
  -10^4 <= nums[i] <= 10^4
  k is in the range [1, number of distinct elements]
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
mvn -q -pl 09-heaps/02-top-k-frequent-elements test
```

---

© PotentialX — https://potentialx.tech
