# Merge Overlapping Intervals

Arrays 04 - Merge Overlapping Intervals · Level: Medium

```text
Given a list of intervals [start, end], merge all the ones that
overlap and return the intervals that remain, with no overlaps.

Example 1:  intervals = [[1,3],[2,6],[8,10],[15,18]]
            ->  [[1,6],[8,10],[15,18]]
Example 2:  intervals = [[1,4],[4,5]]  ->  [[1,5]]
Example 3:  intervals = [[4,7],[1,4]]  ->  [[1,7]]

Constraints:
  1 <= intervals.length <= 10^4,  intervals[i].length == 2
  0 <= start <= end <= 10^4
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
mvn -q -pl 03-arrays/04-merge-overlapping-intervals test
```

---

© PotentialX — https://potentialx.tech
