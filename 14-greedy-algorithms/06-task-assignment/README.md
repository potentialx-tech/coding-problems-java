# Task Assignment

Greedy Algorithms 06 - Task Assignment · Level: Medium

```text
You have k workers and an array tasks of 2k durations. Each worker gets
exactly two tasks and does them one after the other; all workers run at
the same time. The job ends when the slowest worker finishes. Split the
tasks so the job ends as early as possible and return the k pairs of
indices. If there are several optimal answers, any of them is accepted.

Example 1:  k = 2, tasks = [3, 5, 2, 3] -> [[2, 1], [0, 3]]
  Durations 2 + 5 = 7 and 3 + 3 = 6: it ends at 7.
Example 2:  k = 3, tasks = [3, 5, 4, 2, 4, 6] -> [[3, 5], [0, 1], [2, 4]]
  2 + 6, 3 + 5 and 4 + 4: all three pairs take 8.
Example 3:  k = 1, tasks = [4, 7] -> [[0, 1]]
  A single worker does both: 11.

Constraints:
  1 <= k <= 10^5
  tasks.length == 2k
  1 <= tasks[i] <= 10^5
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
mvn -q -pl 14-greedy-algorithms/06-task-assignment test
```

---

© PotentialX — https://potentialx.tech
