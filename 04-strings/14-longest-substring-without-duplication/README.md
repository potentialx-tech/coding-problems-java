# Longest Substring Without Duplication

Strings 14 - Longest Substring Without Duplication · Level: Hard

```text
Given a string s, return the length of the longest contiguous substring
in which no character appears more than once.

Example 1:  s = "abcabcbb"  ->  3   (the substring "abc")
Example 2:  s = "bbbbb"     ->  1   (the substring "b")
Example 3:  s = "pwwkew"    ->  3   (the substring "wke")

Constraints:
  0 <= s.length <= 5 * 10^4
  s consists of letters, digits, symbols and spaces.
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
mvn -q -pl 04-strings/14-longest-substring-without-duplication test
```

---

© PotentialX — https://potentialx.tech
