# Min Number Of Coins For Change

Dynamic Programming 02 - Min Number Of Coins For Change · Level: Medium

```text
You are given coins of different denominations (as many of each as
you want) and an amount. Return the fewest coins that add up to
exactly that amount, or -1 if it is not possible.

Example 1:  coins = [1,2,5], amount = 11   ->  3
Example 2:  coins = [2], amount = 3        ->  -1
Example 3:  coins = [1], amount = 0        ->  0

Constraints:
  1 <= coins.length <= 12
  1 <= coins[i] <= 2^31 - 1
  0 <= amount <= 10^4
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
mvn -q -pl 15-dynamic-programming/02-min-number-of-coins-for-change test
```

---

© PotentialX — https://potentialx.tech
