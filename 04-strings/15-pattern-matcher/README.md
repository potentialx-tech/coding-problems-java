# Pattern Matcher

Strings 15 - Pattern Matcher · Level: Hard

```text
Given a pattern and a string s, return true if s follows the pattern:
each letter maps to a non-empty piece of s, and replacing every letter
with its piece gives exactly s. Equal letters map to the same piece;
different letters map to different pieces.

Example 1:  pattern = "abab", s = "redblueredblue"  ->  true
Example 2:  pattern = "aaaa", s = "asdasdasdasd"    ->  true
Example 3:  pattern = "aabb", s = "xyzabcxzyabc"    ->  false

Constraints:
  1 <= pattern.length, s.length <= 20
  pattern and s contain only lowercase English letters.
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
mvn -q -pl 04-strings/15-pattern-matcher test
```

---

© PotentialX — https://potentialx.tech
