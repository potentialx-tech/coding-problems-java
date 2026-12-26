# Caesar Cipher Encryptor

Strings 06 - Caesar Cipher Encryptor · Level: Easy

```text
You get a lowercase string s and an array shifts of the same length.
Shifting a letter means replacing it with the next one in the
alphabet; after "z" comes "a". For each i, shift each of the first
i + 1 letters of s, shifts[i] times. Return the final string after
all the shifts are applied.

Example 1:  s = "abc", shifts = [3,5,9]  ->  "rpl"
Example 2:  s = "aaa", shifts = [1,2,3]  ->  "gfd"

Constraints:
  1 <= s.length <= 10^5,  shifts.length == s.length
  s consists of only lowercase English letters.
  0 <= shifts[i] <= 10^9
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
mvn -q -pl 04-strings/06-caesar-cipher-encryptor test
```

---

© PotentialX — https://potentialx.tech
