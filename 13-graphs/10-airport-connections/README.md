# Airport Connections

Graphs 10 - Airport Connections · Level: Very Hard

```text
You are given a directed acyclic graph with n nodes, numbered from 0 to
n - 1, and a list of edges where edges[i] = [from, to] is an edge from
from to to. Find the smallest set of nodes from which every node in the
graph can be reached. It is guaranteed that this set is unique. Return
the nodes in any order.

Example 1:  n = 6, edges = [[0,1],[0,2],[2,5],[3,4],[4,2]]
            ->  [0,3]
  Explanation: from 0 you reach 1, 2 and 5; from 3 you reach 4, 2 and 5.
  No single node reaches all of them.

Example 2:  n = 5, edges = [[0,1],[2,1],[3,1],[1,4],[2,4]]
            ->  [0,2,3]
  Explanation: no edge points into 0, 2 or 3, so we must start
  from them.

Constraints:
  2 <= n <= 10^5
  1 <= edges.length <= min(10^5, n * (n - 1) / 2)
  edges[i].length == 2
  0 <= from, to < n
  All edges are distinct.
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
mvn -q -pl 13-graphs/10-airport-connections test
```

---

© PotentialX — https://potentialx.tech
