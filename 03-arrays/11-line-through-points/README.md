# Line Through Points

Arrays 11 - Line Through Points · Level: Very Hard

```text
Given an array points where points[i] = [xi, yi] is a point on
the plane, return the largest number of points that lie on the
same straight line.

Example 1:
  Input: points = [[1,1],[2,2],[3,3]]
  Output: 3
  Explanation: all three points lie on the line y = x.

Example 2:
  Input: points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
  Output: 4
  Explanation: [3,2], [4,1], [2,3] and [1,4] lie on the line
  x + y = 5.

Constraints:
  1 <= points.length <= 300
  points[i].length == 2
  -10^4 <= xi, yi <= 10^4
  All the points are unique.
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
mvn -q -pl 03-arrays/11-line-through-points test
```

---

© PotentialX — https://potentialx.tech
