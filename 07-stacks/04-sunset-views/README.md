# Sunset Views

Stacks 04 - Sunset Views · Level: Medium

```text
You get heights, the heights of n buildings in a row. The ocean is
to the right of the last one. A building has an ocean view if every
building to its right is shorter than it. Return the indices of the
buildings with an ocean view, in increasing order.

Example 1:
  Input: heights = [4,2,3,1]
  Output: [0,2,3]
  Explanation: building 1 has no view because building 2 is taller.

Example 2:
  Input: heights = [4,3,2,1]
  Output: [0,1,2,3]
  Explanation: the heights go down, so every building has a view.

Example 3:
  Input: heights = [1,3,2,4]
  Output: [3]
  Explanation: the last one is the tallest and blocks all the others.

Constraints:
  1 <= heights.length <= 10^5
  1 <= heights[i] <= 10^9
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
mvn -q -pl 07-stacks/04-sunset-views test
```

---

© PotentialX — https://potentialx.tech
