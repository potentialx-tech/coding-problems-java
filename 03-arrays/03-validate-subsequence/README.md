# Validate Subsequence

Arrays 03 - Validate Subsequence · Level: Easy

```text
Given two strings s and t, return true if s is a subsequence of t:
that is, if s can be obtained by deleting zero or more letters
from t without changing the order of the remaining ones.
Otherwise, return false.

Example 1:  s = "abc", t = "ahbgdc"  ->  true
Example 2:  s = "axc", t = "ahbgdc"  ->  false

Constraints:
  0 <= s.length <= 100
  0 <= t.length <= 10^4
  s and t consist only of lowercase English letters.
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
mvn -q -pl 03-arrays/03-validate-subsequence test
```

---

© PotentialX — https://potentialx.tech
