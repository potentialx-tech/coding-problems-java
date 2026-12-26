# Three Number Sum

Arrays 05 - Three Number Sum · Level: Medium

```text
Given an integer array, return every triplet of elements at
different positions whose sum is zero. The answer must not
contain the same triplet twice.

Example 1:  nums = [-1,0,1,2,-1,-4]  ->  [[-1,-1,2],[-1,0,1]]
Example 2:  nums = [0,1,1]           ->  []
Example 3:  nums = [0,0,0]           ->  [[0,0,0]]

Constraints:
  3 <= nums.length <= 3000
  -10^5 <= nums[i] <= 10^5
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
mvn -q -pl 03-arrays/05-three-number-sum test
```

---

© PotentialX — https://potentialx.tech
