# Min Rewards

Arrays 10 - Min Rewards · Level: Hard

```text
There are n children standing in a line, and each one has a rating,
ratings[i]. You give them candies following two rules:
  - Each child gets at least one candy.
  - A child with a higher rating than an adjacent neighbor
    gets more candies than that neighbor.
Return the minimum total number of candies you need.

Example 1:
  Input: ratings = [1,0,2]
  Output: 5
  Explanation: you give 2, 1 and 2 candies.

Example 2:
  Input: ratings = [1,2,2]
  Output: 4
  Explanation: you give 1, 2 and 1; the third child ties with
  its neighbor, so it does not need more than that neighbor.

Example 3:
  Input: ratings = [1,3,4,5,2]
  Output: 11
  Explanation: you give 1, 2, 3, 4 and 1.

Constraints:
  n == ratings.length
  1 <= n <= 2 * 10^4
  0 <= ratings[i] <= 2 * 10^4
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
mvn -q -pl 03-arrays/10-min-rewards test
```

---

© PotentialX — https://potentialx.tech
