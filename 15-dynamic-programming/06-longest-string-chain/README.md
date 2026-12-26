# Longest String Chain

Dynamic Programming 06 - Longest String Chain · Level: Very Hard

```text
You get a list of lowercase words. Word A is a predecessor of B
if you can insert exactly one letter anywhere in A, without moving
the other letters, and get B. A chain is a sequence of words where
each one is a predecessor of the next. Return the length of the
longest chain that can be built with words from the list.
A single word is a chain of length 1.

Example 1:  words = ["a","b","ba","bca","bda","bdca"]  ->  4
  Explanation: "a" -> "ba" -> "bda" -> "bdca".

Example 2:  words = ["xbc","pcxbcf","xb","cxbc","pcxbc"]  ->  5
  Explanation: "xb" -> "xbc" -> "cxbc" -> "pcxbc" -> "pcxbcf".

Example 3:  words = ["abcd","dbqca"]  ->  1
  Explanation: the letters do not stay in the same order.

Constraints:
  1 <= words.length <= 1000
  1 <= words[i].length <= 16
  words[i] has only lowercase letters.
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
mvn -q -pl 15-dynamic-programming/06-longest-string-chain test
```

---

© PotentialX — https://potentialx.tech
