# Water Area

Dynamic Programming 04 - Water Area · Level: Hard

```text
You get n non-negative integers that represent the heights of columns
of width 1 placed side by side. After it rains, water gets trapped
between the columns. Return how many units of water are trapped
in total.

Example 1:  height = [0,1,0,2,1,0,1,3,2,1,2,1]  ->  6
  Explanation: 6 units collect in the gaps between columns.

Example 2:  height = [4,2,0,3,2,5]  ->  9
  Explanation: 0 + 2 + 4 + 1 + 2 + 0 = 9.

Constraints:
  n == height.length
  1 <= n <= 2 * 10^4
  0 <= height[i] <= 10^5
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
mvn -q -pl 15-dynamic-programming/04-water-area test
```

---

© PotentialX — https://potentialx.tech
