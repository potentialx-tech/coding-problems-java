# Optimal Freelancing

Greedy Algorithms 02 - Optimal Freelancing · Level: Easy

```text
You are a freelancer and you have 7 days to work, starting today.
Each job takes one full day and is described as [deadline, payment]:
it must be done no later than day deadline (today is day 1), and it
pays payment. You can only do one job per day. Return the most
you can earn this week.

Example 1:  jobs = [[1, 5], [1, 3], [2, 4]]  ->  9
  Day 1 the 5, day 2 the 4. The 3 does not fit.
Example 2:  jobs = [[2, 10], [2, 8], [1, 9], [3, 1]]  ->  20
  Day 1 the 9, day 2 the 10, day 3 the 1.
Example 3:  jobs = [[10, 1], [10, 2], [10, 3], [10, 4],
                    [10, 5], [10, 6], [10, 7], [10, 8]]  ->  35
  There are only 7 days: the one that pays 1 is left out.

Constraints:
  0 <= jobs.length <= 10^5
  1 <= deadline <= 10^5
  1 <= payment <= 10^4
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
mvn -q -pl 14-greedy-algorithms/02-optimal-freelancing test
```

---

© PotentialX — https://potentialx.tech
