# Find Three Largest Numbers

Searching 02 - Find Three Largest Numbers · Level: Easy

```text
You get an integer array nums. Return the third largest
value among the distinct values of the array. If there
are not three distinct values, return the largest one.

Example 1:
  Input: nums = [3,2,1]
  Output: 1
  Explanation: the distinct values are 3, 2 and 1; the third is 1.

Example 2:
  Input: nums = [1,2]
  Output: 2
  Explanation: there are only two distinct values; return the largest.

Example 3:
  Input: nums = [2,2,3,1]
  Output: 1
  Explanation: the repeated 2 counts only once: 3, 2 and 1.

Constraints:
  1 <= nums.length <= 10^4
  -2^31 <= nums[i] <= 2^31 - 1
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
mvn -q -pl 05-searching/02-find-three-largest-numbers test
```

---

© PotentialX — https://potentialx.tech
