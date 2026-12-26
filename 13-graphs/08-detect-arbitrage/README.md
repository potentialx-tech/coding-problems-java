# Detect Arbitrage

Graphs 08 - Detect Arbitrage · Level: Very Hard

```text
There are n cities, numbered from 0 to n - 1, and a list of flights where
flights[i] = [from, to, price] is a direct flight from from to to with
that price. Return the cheapest price to get from src to dst with at
most k stops. If there is no possible route, return -1.

Example 1:  n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],
                              [1,3,600],[2,3,200]],
            src = 0, dst = 3, k = 1  ->  700
  0 -> 1 -> 3 costs 700 with one stop; 0 -> 1 -> 2 -> 3 costs 400,
  but it uses two stops.
Example 2:  n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]],
            src = 0, dst = 2, k = 1  ->  200
Example 3:  same as 2, but k = 0  ->  500 (only the direct flight)

Constraints:
  1 <= n <= 100,  1 <= price <= 10^4
  0 <= from, to < n,  from != to;  no repeated flights
  0 <= src, dst, k < n,  src != dst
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
mvn -q -pl 13-graphs/08-detect-arbitrage test
```

---

© PotentialX — https://potentialx.tech
