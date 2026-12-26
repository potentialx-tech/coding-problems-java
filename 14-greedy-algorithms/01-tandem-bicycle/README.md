# Tandem Bicycle

Greedy Algorithms 01 - Tandem Bicycle · Level: Easy

```text
There are n riders in red jerseys and n riders in blue jerseys, and
each tandem bicycle carries one rider of each color. A tandem moves at
the speed of the faster of its two riders. Given the speeds of both
groups and a boolean fastest, form the n pairs and return the total
speed of all the tandems: the maximum possible if fastest is true,
and the minimum possible if it is false.

Example 1:  red = [1, 4], blue = [2, 3], fastest = true  ->  7
  (4 with 2) + (1 with 3) = 4 + 3.
Example 2:  red = [3, 6, 1], blue = [5, 2, 4], fastest = true  ->  15
  (6 with 2) + (3 with 4) + (1 with 5) = 6 + 4 + 5.
Example 3:  red = [3, 6, 1], blue = [5, 2, 4], fastest = false  ->  12
  (6 with 5) + (3 with 4) + (1 with 2) = 6 + 4 + 2.

Constraints:
  1 <= n <= 10^5
  1 <= each speed <= 10^4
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
mvn -q -pl 14-greedy-algorithms/01-tandem-bicycle test
```

---

© PotentialX — https://potentialx.tech
