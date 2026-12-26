# Shifted Binary Search

Searching 04 - Shifted Binary Search · Level: Hard

```text
An array of distinct integers was sorted in ascending order and
then rotated at an unknown pivot. Given a target, return its
index, or -1 if it is not in the array. It must run in O(log n) time.

Example 1:  nums = [4,5,6,7,0,1,2], target = 0  ->  4
Example 2:  nums = [4,5,6,7,0,1,2], target = 3  ->  -1
Example 3:  nums = [1], target = 0              ->  -1

Constraints:
  1 <= nums.length <= 5000
  -10^4 <= nums[i], target <= 10^4,  all values distinct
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
mvn -q -pl 05-searching/04-shifted-binary-search test
```

---

© PotentialX — https://potentialx.tech
