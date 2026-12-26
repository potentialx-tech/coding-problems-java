# Generate Document

Strings 04 - Generate Document · Level: Easy

```text
Given two strings, ransomNote and magazine, return true if ransomNote
can be built using the letters of magazine, and false otherwise.
Each letter of magazine can be used only once.

Example 1:  ransomNote = "a",  magazine = "b"    ->  false
Example 2:  ransomNote = "aa", magazine = "ab"   ->  false
Example 3:  ransomNote = "aa", magazine = "aab"  ->  true

Constraints:
  1 <= ransomNote.length, magazine.length <= 10^5
  ransomNote and magazine consist only of lowercase English letters.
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
mvn -q -pl 04-strings/04-generate-document test
```

---

© PotentialX — https://potentialx.tech
