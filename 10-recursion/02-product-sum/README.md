# Product Sum

Recursion 02 - Product Sum · Level: Easy

```text
You are given a "special" array: each element is an integer or another
special array. Its product sum is the sum of its elements, where every
nested array contributes its own product sum multiplied by its depth.
The outer array has depth 1, an array inside it has depth 2, and so on.

Example 1:  [1, [2, 3], 4]  ->  15
  1 + 4 + 2 * (2 + 3) = 15.
Example 2:  [[1, [2]], 3]  ->  17
  3 + 2 * (1 + 3 * 2) = 17.
Example 3:  [2, [-1, [4]], 3]  ->  27
  2 + 3 + 2 * (-1 + 3 * 4) = 27.

Constraints:
  0 <= total number of integers <= 10^4
  -100 <= each integer <= 100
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
mvn -q -pl 10-recursion/02-product-sum test
```

---

© PotentialX — https://potentialx.tech
