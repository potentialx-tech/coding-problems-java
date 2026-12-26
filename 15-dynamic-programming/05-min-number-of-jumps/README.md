# Min Number Of Jumps

Dynamic Programming 05 - Min Number Of Jumps · Level: Hard

```text
You get an array nums and you start at index 0. The value nums[i]
is the longest jump you can make from index i: you may land on any
index from i + 1 to i + nums[i]. Return the minimum number of jumps
needed to reach the last index. The last index is always reachable.

Example 1:  nums = [2,3,1,1,4]  ->  2
  Explanation: jump 1 step to the 3, then 3 steps to the end.

Example 2:  nums = [2,3,0,1,4]  ->  2

Constraints:
  1 <= nums.length <= 10^4
  0 <= nums[i] <= 1000
  It is guaranteed that nums[n - 1] can be reached.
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
mvn -q -pl 15-dynamic-programming/05-min-number-of-jumps test
```

---

© PotentialX — https://potentialx.tech
