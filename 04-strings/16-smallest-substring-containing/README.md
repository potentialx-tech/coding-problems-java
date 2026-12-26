# Smallest Substring Containing

Strings 16 - Smallest Substring Containing · Level: Very Hard

```text
You are given two strings, s and t. Return the shortest contiguous
piece of s that contains every character of t, repeats included.
If there is none, return the empty string "".

Example 1:  s = "ADOBECODEBANC", t = "ABC"  ->  "BANC"
Example 2:  s = "a", t = "a"               ->  "a"
Example 3:  s = "a", t = "aa"              ->  ""

Constraints:
  1 <= s.length, t.length <= 10^5
  s and t consist of uppercase and lowercase English letters.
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
mvn -q -pl 04-strings/16-smallest-substring-containing test
```

---

© PotentialX — https://potentialx.tech
