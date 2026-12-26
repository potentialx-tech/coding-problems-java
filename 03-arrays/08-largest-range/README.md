# Largest Range

Arrays 08 - Largest Range · Level: Hard

```text
Given an unsorted array of integers nums, return the length of the
longest sequence of consecutive integers (going up by one, with no
gaps) that can be formed with its values, no matter what position
they are in. Your algorithm must run in O(n) time.

Example 1:  nums = [100,4,200,1,3,2]        ->  4
Example 2:  nums = [0,3,7,2,5,8,4,6,0,1]    ->  9
Example 3:  nums = [1,0,1,2]                ->  3

Constraints:
  0 <= nums.length <= 10^5
  -10^9 <= nums[i] <= 10^9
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
mvn -q -pl 03-arrays/08-largest-range test
```

---

© PotentialX — https://potentialx.tech
