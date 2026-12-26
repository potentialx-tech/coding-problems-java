# Two-Edge-Connected Graph

Graphs 09 - Two-Edge-Connected Graph · Level: Very Hard

```text
There are n servers, numbered from 0 to n - 1, joined by undirected
connections, where connections[i] = [a, b] links servers a and b.
Every server can reach every other one, directly or indirectly.
A connection is critical if removing it leaves some server unable
to reach another. Return all critical connections, in any order.

Example 1:  n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
            ->  [[1,3]]
  Explanation: 0, 1 and 2 form a cycle; if [1,3] is cut,
  server 3 is isolated. [[3,1]] is also accepted.

Example 2:  n = 2, connections = [[0,1]]  ->  [[0,1]]

Constraints:
  2 <= n <= 10^5
  n - 1 <= connections.length <= 10^5
  0 <= a, b <= n - 1,  a != b
  There are no repeated connections.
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
mvn -q -pl 13-graphs/09-two-edge-connected-graph test
```

---

© PotentialX — https://potentialx.tech
