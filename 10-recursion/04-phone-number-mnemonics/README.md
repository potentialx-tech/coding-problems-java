# Phone Number Mnemonics

Recursion 04 - Phone Number Mnemonics · Level: Medium

```text
On a phone keypad, each digit from 2 to 9 has letters:
2 abc, 3 def, 4 ghi, 5 jkl, 6 mno, 7 pqrs, 8 tuv, 9 wxyz. The digits 0
and 1 have no letters and stand for themselves. Given a phone number
as a string of digits, return every word that can be formed by
picking one character per digit, in any order.

Example 1:  phone = "2"  ->  ["a", "b", "c"]
Example 2:  phone = "23"
  ->  ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]
  3 options times 3 options: 9 words.
Example 3:  phone = "1905"
  ->  ["1w0j", "1w0k", "1w0l", "1x0j", ... , "1z0l"]
  The 1 and the 0 stay fixed: 4 * 3 = 12 words.

Constraints:
  1 <= phone.length <= 10
  phone contains only digits from 0 to 9.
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
mvn -q -pl 10-recursion/04-phone-number-mnemonics test
```

---

© PotentialX — https://potentialx.tech
