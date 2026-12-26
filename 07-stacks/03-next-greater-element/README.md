# Next Greater Element

Stacks 03 - Next Greater Element · Level: Medium

```text
You get a circular array nums: after the last element comes the
first one again. For each position, return the first number that
is greater, moving forward and wrapping around if needed. If there
is none, use -1.

Example 1:
  Input:  nums = [1,2,1]
  Output: [2,-1,2]
  Explanation: the last 1 wraps around and finds the 2.

Example 2:
  Input:  nums = [1,2,3,4,3]
  Output: [2,3,4,-1,4]
  Explanation: nothing is greater than the 4; the last 3 finds it
  after wrapping around.

Constraints:
  1 <= nums.length <= 10^4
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
mvn -q -pl 07-stacks/03-next-greater-element test
```

---

© PotentialX — https://potentialx.tech
