# Merge Sorted Arrays

Heaps 06 - Merge Sorted Arrays · Level: Very Hard

```text
You get an array `lists` with k linked lists, each one sorted in
ascending order. Merge them all into a single sorted list and
return its head.

Example 1:  lists = [[1,4,5],[1,3,4],[2,6]]  ->  [1,1,2,3,4,4,5,6]
  Merging the three lists in order gives 1,1,2,3,4,4,5,6.
Example 2:  lists = []    ->  []
Example 3:  lists = [[]]  ->  []

Constraints:
  k == lists.length
  0 <= k <= 10^4
  0 <= lists[i].length <= 500
  -10^4 <= lists[i][j] <= 10^4
  Each lists[i] is sorted in ascending order.
  The total length of all lists does not exceed 10^4.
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
mvn -q -pl 09-heaps/06-merge-sorted-arrays test
```

---

© PotentialX — https://potentialx.tech
