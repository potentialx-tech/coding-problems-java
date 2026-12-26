# Max Subset Sum No Adjacent

Dynamic Programming 01 - Max Subset Sum No Adjacent · Level: Medium

```text
There is a row of houses, and nums[i] is the money stored in house i.
If two neighboring houses are taken on the same night, the alarm goes
off. Return the largest amount of money that can be collected without
ever taking two houses that sit next to each other.

Example 1:  nums = [1,2,3,1]  ->  4
  Explanation: house 0 (1) + house 2 (3) = 4.

Example 2:  nums = [2,7,9,3,1]  ->  12
  Explanation: house 0 (2) + house 2 (9) + house 4 (1) = 12.

Constraints:
  1 <= nums.length <= 100
  0 <= nums[i] <= 400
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
mvn -q -pl 15-dynamic-programming/01-max-subset-sum-no-adjacent test
```

---

© PotentialX — https://potentialx.tech
