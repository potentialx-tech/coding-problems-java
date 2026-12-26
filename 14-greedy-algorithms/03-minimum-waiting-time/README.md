# Minimum Waiting Time

Greedy Algorithms 03 - Minimum Waiting Time · Level: Easy

```text
You are given an array of positive integers: the duration of each query
that has to run, one at a time and in any order you choose. The waiting
time of a query is the sum of the durations of the queries that run
before it. Return the minimum possible sum of the waiting times.

Example 1:  queries = [5, 1, 3]  ->  5
  Order 1, 3, 5: waits 0 + 1 + (1 + 3) = 5.
Example 2:  queries = [2, 2, 7, 1]  ->  9
  Order 1, 2, 2, 7: waits 0 + 1 + 3 + 5 = 9.
Example 3:  queries = [4]  ->  0
  The only query does not wait.

Constraints:
  1 <= queries.length <= 10^5
  1 <= queries[i] <= 10^4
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
mvn -q -pl 14-greedy-algorithms/03-minimum-waiting-time test
```

---

© PotentialX — https://potentialx.tech
