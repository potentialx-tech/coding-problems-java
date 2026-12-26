# Max Profit With K Transactions

Dynamic Programming 07 - Max Profit With K Transactions · Level: Very Hard

```text
You get an integer k and an array prices, where prices[i] is the price
of a stock on day i. Return the maximum profit you can make with
at most k transactions. A transaction is buying and then selling.
You can only hold one share at a time: before you buy again, you
have to sell.

Example 1:  k = 2, prices = [2,4,1]  ->  2
  Explanation: buy at 2 and sell at 4.

Example 2:  k = 2, prices = [3,2,6,5,0,3]  ->  7
  Explanation: buy at 2 and sell at 6 (profit 4); buy at 0 and sell
  at 3 (profit 3). Total: 7.

Constraints:
  1 <= k <= 100
  1 <= prices.length <= 1000
  0 <= prices[i] <= 1000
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
mvn -q -pl 15-dynamic-programming/07-max-profit-with-k-transactions test
```

---

© PotentialX — https://potentialx.tech
