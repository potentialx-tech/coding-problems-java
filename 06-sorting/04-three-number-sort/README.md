# Three Number Sort

Sorting 04 - Three Number Sort · Level: Medium

```text
The array nums only holds zeros, ones and twos, like three
colors. Arrange it in the same array so the zeros come first,
then the ones, and the twos at the end. Do not use the sorting
methods of Java. Try to do it in a single pass.

Example 1:
  Input:  nums = [2,0,2,1,1,0]
  Output: [0,0,1,1,2,2]
  Explanation: two zeros, two ones and two twos, in that order.

Example 2:
  Input:  nums = [2,0,1]
  Output: [0,1,2]
  Explanation: one number of each value.

Constraints:
  1 <= nums.length <= 300
  nums[i] is 0, 1 or 2.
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
mvn -q -pl 06-sorting/04-three-number-sort test
```

---

© PotentialX — https://potentialx.tech
