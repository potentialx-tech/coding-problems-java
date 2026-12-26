# Balanced Brackets

Stacks 01 - Balanced Brackets · Level: Medium

```text
Given a string s with only ( ) [ ] { }, decide whether it is valid:
every symbol that opens must be closed by one of the same type,
and in the correct order.

Example 1:  s = "()"      ->  true
Example 2:  s = "()[]{}"  ->  true
Example 3:  s = "(]"      ->  false

Constraints:
  1 <= s.length <= 10^4
  s consists only of the characters ()[]{}.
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
mvn -q -pl 07-stacks/01-balanced-brackets test
```

---

© PotentialX — https://potentialx.tech
