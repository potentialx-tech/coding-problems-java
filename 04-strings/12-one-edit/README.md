# One Edit

Strings 12 - One Edit · Level: Medium

```text
Given two strings s and t, return true if they are exactly one
edit apart. An edit is inserting, deleting or replacing a single
character. If the strings are equal, the answer is false.

Example 1:  s = "ab",   t = "acb"   ->  true
Example 2:  s = "",     t = ""      ->  false
Example 3:  s = "1203", t = "1213"  ->  true

Constraints:
  0 <= s.length, t.length <= 10^4
  s and t consist of lowercase letters, uppercase letters and digits.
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
mvn -q -pl 04-strings/12-one-edit test
```

---

© PotentialX — https://potentialx.tech
