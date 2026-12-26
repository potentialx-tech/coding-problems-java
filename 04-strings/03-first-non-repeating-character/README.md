# First Non-Repeating Character

Strings 03 - First Non-Repeating Character · Level: Easy

```text
You get a string s. Find the first letter that appears exactly once
in the whole string and return its index. If every letter repeats,
return -1.

Example 1:  s = "coding"        ->  0
Example 2:  s = "lovelycode"    ->  2
Example 3:  s = "aabb"          ->  -1

Constraints:
  1 <= s.length <= 10^5
  s consists of only lowercase English letters.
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
mvn -q -pl 04-strings/03-first-non-repeating-character test
```

---

© PotentialX — https://potentialx.tech
