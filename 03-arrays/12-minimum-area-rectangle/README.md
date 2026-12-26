# Minimum Area Rectangle

Arrays 12 - Minimum Area Rectangle · Level: Very Hard

```text
You are given an array points where points[i] = [xi, yi] is a point
on the plane. Return the minimum area of a rectangle with sides
parallel to the X and Y axes whose four corners are points from
the array. If no rectangle can be formed, return 0.

Example 1:
  Input: points = [[1,1],[1,3],[3,1],[3,3],[2,2]]
  Output: 4
  Explanation: the square with corners at (1,1) and (3,3).

Example 2:
  Input: points = [[1,1],[1,3],[3,1],[3,3],[4,1],[4,3]]
  Output: 2
  Explanation: the rectangle with corners at (3,1) and (4,3).

Example 3:
  Input: points = [[1,1],[2,2],[3,3]]
  Output: 0
  Explanation: these points do not form any rectangle.

Constraints:
  1 <= points.length <= 500
  points[i].length == 2
  0 <= xi, yi <= 4 * 10^4
  All the points are distinct.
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
mvn -q -pl 03-arrays/12-minimum-area-rectangle test
```

---

© PotentialX — https://potentialx.tech
