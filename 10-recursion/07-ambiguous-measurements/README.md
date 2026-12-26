# Ambiguous Measurements

Recursion 07 - Ambiguous Measurements · Level: Hard

```text
You have imprecise measuring cups: the cup [a, b] always pours between a
and b milliliters, but you do not know exactly how much. You can use each
cup as many times as you want, and you cannot pour any liquid out. Given
the ranges of the cups and a target range [low, high], say whether you can
guarantee that the total poured lands within [low, high], no matter how
much each cup pours.

Example 1:  cups = [[50, 60], [100, 120]], low = 130, high = 180  ->  true
  One of each gives between 150 and 180.
Example 2:  cups = [[50, 65]], low = 100, high = 120  ->  false
  One cup does not reach 100, and two can give up to 130.
Example 3:  cups = [[15, 22]], low = 30, high = 45  ->  true
  Two cups give between 30 and 44.

Constraints:
  1 <= cups.length <= 20
  1 <= a <= b <= 1000
  0 <= low <= high <= 1000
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
mvn -q -pl 10-recursion/07-ambiguous-measurements test
```

---

© PotentialX — https://potentialx.tech
