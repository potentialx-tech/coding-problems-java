# Insertion Sort

Sorting 02 - Insertion Sort · Level: Easy

```text
Given an array of integers nums, sort it in ascending order and
return it. Do it with Insertion Sort, without using the built-in
sorting methods of Java.

Example 1:
  Input:  nums = [5,2,3,1]
  Output: [1,2,3,5]
  Explanation: the 5 moves to the end and the 1 to the front.

Example 2:
  Input:  nums = [5,1,1,2,0,0]
  Output: [0,0,1,1,2,5]
  Explanation: repeated values end up next to each other.

Constraints:
  1 <= nums.length <= 5 * 10^4
  -5 * 10^4 <= nums[i] <= 5 * 10^4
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
mvn -q -pl 06-sorting/02-insertion-sort test
```

---

© PotentialX — https://potentialx.tech
