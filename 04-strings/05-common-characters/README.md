# Common Characters

Strings 05 - Common Characters · Level: Easy

```text
Given an array of strings words, return all the letters that
appear in every word, including duplicates: if a letter shows up
twice in every word, it appears twice in the answer. You may
return the answer in any order.

Example 1:  words = ["bella","label","roller"]  ->  ["e","l","l"]
Example 2:  words = ["cool","lock","cook"]     ->  ["c","o"]

Constraints:
  1 <= words.length <= 100
  1 <= words[i].length <= 100
  words[i] consists of lowercase English letters.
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
mvn -q -pl 04-strings/05-common-characters test
```

---

© PotentialX — https://potentialx.tech
