# Minimum Characters For Words

Strings 13 - Minimum Characters For Words · Level: Medium

```text
You are given two arrays of words, words1 and words2. A word b
fits in a word a if every letter of b appears in a at least as many
times. A word from words1 is universal if every word from words2
fits in it. Return all the universal words from words1.

words1 = ["lemon","apple","orange","grape","mango"]
Example 1:  words2 = ["e","o"]    ->  ["lemon","orange"]
Example 2:  words2 = ["p","e"]    ->  ["apple","grape"]
Example 3:  words2 = ["pp","ae"]  ->  ["apple"]

Constraints:
  1 <= words1.length, words2.length <= 10^4
  1 <= words1[i].length, words2[i].length <= 10
  Lowercase letters only; the words in words1 are distinct.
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
mvn -q -pl 04-strings/13-minimum-characters-for-words test
```

---

© PotentialX — https://potentialx.tech
