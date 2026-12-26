# Longest Balanced Substring

Strings 17 - Longest Balanced Substring · Level: Very Hard

```text
You are given a string s made only of "(" and ")". Return the
length of the longest contiguous piece that is well formed: every
opening one is closed later, and none closes before one opened.

Example 1:  s = "(()"     ->  2
Example 2:  s = ")()())"  ->  4
Example 3:  s = ""        ->  0

Constraints:
  0 <= s.length <= 3 * 10^4
  s[i] is "(" or ")".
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
mvn -q -pl 04-strings/17-longest-balanced-substring test
```

---

© PotentialX — https://potentialx.tech
