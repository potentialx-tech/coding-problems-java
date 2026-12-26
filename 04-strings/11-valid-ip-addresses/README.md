# Valid IP Addresses

Strings 11 - Valid IP Addresses · Level: Medium

```text
A valid IP address is four numbers between 0 and 255 separated by
dots, with no leading zeros: "0" is fine, "01" is not. You are
given a string s of digits only. Return all the valid IP addresses
formed by inserting three dots into s, without changing or moving
any digit. The order does not matter.

Example 1:  s = "25525511135"
            ->  ["255.255.11.135", "255.255.111.35"]
Example 2:  s = "0000"  ->  ["0.0.0.0"]
Example 3:  s = "101023"
            ->  ["1.0.10.23", "1.0.102.3", "10.1.0.23",
                 "10.10.2.3", "101.0.2.3"]

Constraints:
  1 <= s.length <= 20
  s consists of digits only.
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
mvn -q -pl 04-strings/11-valid-ip-addresses test
```

---

© PotentialX — https://potentialx.tech
