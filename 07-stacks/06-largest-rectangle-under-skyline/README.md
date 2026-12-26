# Largest Rectangle Under Skyline

Stacks 06 - Largest Rectangle Under Skyline · Level: Hard

```text
You get heights, the heights of some bars of width 1 placed
next to each other. Return the area of the largest rectangle
that fits completely inside the bars.

Example 1:
  Input:  heights = [2,1,5,6,2,3]
  Output: 10
  Explanation: the bars of 5 and 6 form a rectangle 5 tall and 2 wide.

Example 2:
  Input:  heights = [2,4]
  Output: 4
  Explanation: the bar of 4 alone, or both bars with height 2.

Constraints:
  1 <= heights.length <= 10^5
  0 <= heights[i] <= 10^4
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
mvn -q -pl 07-stacks/06-largest-rectangle-under-skyline test
```

---

© PotentialX — https://potentialx.tech
