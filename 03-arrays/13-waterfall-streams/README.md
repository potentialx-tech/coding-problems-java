# Waterfall Streams

Arrays 13 - Waterfall Streams · Level: Very Hard

```text
Glasses are stacked in a pyramid: 1 glass in the first row, 2 in
the second, and so on up to 100 rows. Each glass holds exactly one
cup. We pour poured cups into the top glass. When a glass is full,
the excess is split equally between the two glasses right below
it, on the left and on the right.
Return how full the glass number query_glass in row query_row is
(both counted from 0), as a value between 0 and 1.

Example 1:
  Input: poured = 1, query_row = 1, query_glass = 1
  Output: 0.00000
  Explanation: the only cup stays in the top glass.

Example 2:
  Input: poured = 2, query_row = 1, query_glass = 1
  Output: 0.50000
  Explanation: one cup is left over at the top and each glass in
  row 1 gets half of it.

Example 3:
  Input: poured = 100000009, query_row = 33, query_glass = 17
  Output: 1.00000

Constraints:
  0 <= poured <= 10^9
  0 <= query_glass <= query_row < 100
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
mvn -q -pl 03-arrays/13-waterfall-streams test
```

---

© PotentialX — https://potentialx.tech
