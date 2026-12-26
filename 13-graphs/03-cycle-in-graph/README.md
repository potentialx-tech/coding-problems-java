# Cycle In Graph

Graphs 03 - Cycle In Graph · Level: Medium

```text
There are numCourses courses, labeled from 0 to numCourses - 1. Each pair
[a, b] in prerequisites means that you must pass course b before taking
course a. Return true if it is possible to finish all the courses, and
false otherwise.

Example 1:  numCourses = 2, prerequisites = [[1,0]]       ->  true
Example 2:  numCourses = 2, prerequisites = [[1,0],[0,1]] ->  false

Constraints:
  1 <= numCourses <= 2000
  0 <= prerequisites.length <= 5000
  0 <= a, b < numCourses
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
mvn -q -pl 13-graphs/03-cycle-in-graph test
```

---

© PotentialX — https://potentialx.tech
