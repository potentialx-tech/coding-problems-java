# Semordnilap

Strings 07 - Semordnilap · Level: Easy

```text
You are given an array words of distinct strings, each of length
two. Two words form a pair if one is the other written in reverse.
Each word can belong to at most one pair. Return the maximum
number of pairs you can form.

Example 1:  words = ["cd","ac","dc","ca","zz"]  ->  2
Example 2:  words = ["ab","ba","cc"]            ->  1
Example 3:  words = ["aa","ab"]                 ->  0

Constraints:
  1 <= words.length <= 50,  words[i].length == 2
  words consists of distinct strings.
  words[i] contains only lowercase English letters.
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
mvn -q -pl 04-strings/07-semordnilap test
```

---

© PotentialX — https://potentialx.tech
