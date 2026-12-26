# Sort K Sorted Array

Heaps 05 - Sort K Sorted Array · Level: Hard

```text
You are given an array arr and an integer k. Every element of arr
is at most k positions away from the place it would have in the
sorted array. Sort arr in ascending order, in place.

Example 1:  arr = [6,5,3,2,8,10,9], k = 3  ->  [2,3,5,6,8,9,10]
  The 2 is at index 3 and belongs at index 0: three places away.
Example 2:  arr = [1,4,5,2,3,6,7,8,9,10], k = 2  ->  [1,2,3,4,5,6,7,8,9,10]

Constraints:
  1 <= arr.length <= 10^6
  0 <= k < arr.length
  1 <= arr[i] <= 10^6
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
mvn -q -pl 09-heaps/05-sort-k-sorted-array test
```

---

© PotentialX — https://potentialx.tech
