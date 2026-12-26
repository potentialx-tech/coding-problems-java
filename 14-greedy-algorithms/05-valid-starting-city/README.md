# Valid Starting City

Greedy Algorithms 05 - Valid Starting City · Level: Medium

```text
There are n cities on a loop. distances[i] is the distance from city i
to city i + 1, and from the last city you drive back to the first. At
each city you can pick up fuel[i] gallons, and your car gets mpg miles
per gallon. You start with an empty tank, fill up at the starting city,
and must drive the whole loop without running out of fuel before
reaching any city. The total fuel is exactly enough for the loop, and
there is exactly one valid starting city. Return its index.

Example 1:  distances = [30, 20, 10], fuel = [1, 3, 2], mpg = 10  ->  1
  From city 1: 30 - 20 = 10, 10 + 20 - 10 = 20, 20 + 10 - 30 = 0.
Example 2:  distances = [10, 40, 10], fuel = [5, 0, 1], mpg = 10  ->  0
  From city 0: 50 - 10 = 40, 40 + 0 - 40 = 0, 0 + 10 - 10 = 0.
Example 3:  distances = [20, 30, 10], fuel = [1, 0, 5], mpg = 10  ->  2

Constraints:
  1 <= n <= 10^5
  1 <= distances[i] <= 10^4
  0 <= fuel[i] <= 10^4
  1 <= mpg <= 100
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
mvn -q -pl 14-greedy-algorithms/05-valid-starting-city test
```

---

© PotentialX — https://potentialx.tech
