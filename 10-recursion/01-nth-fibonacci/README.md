# Nth Fibonacci

Recursion 01 - Nth Fibonacci · Level: Easy

```text
The Fibonacci sequence starts with 0 and 1, and every term after that is
the sum of the two before it. Given n, return the term F(n).

Example 1:  n = 2  ->  1
  F(2) = F(1) + F(0) = 1 + 0.
Example 2:  n = 3  ->  2
  F(3) = F(2) + F(1) = 1 + 1.
Example 3:  n = 4  ->  3
  F(4) = F(3) + F(2) = 2 + 1.

Constraints:
  0 <= n <= 30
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
mvn -q -pl 10-recursion/01-nth-fibonacci test
```

---

© PotentialX — https://potentialx.tech
