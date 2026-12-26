# Generate Div Tags

Recursion 06 - Generate Div Tags · Level: Hard

```text
Given an integer n, return every string that uses exactly n
opening tags "<div>" and n closing tags "</div>", properly matched:
each closing tag matches an earlier opening tag that is still open.
The order of the answer does not matter.

Example 1:  n = 1  ->  ["<div></div>"]
Example 2:  n = 2  ->  ["<div><div></div></div>", "<div></div><div></div>"]
  One pair inside the other, or two pairs in a row.
Example 3:  n = 3  ->  5 strings, from "<div><div><div></div></div></div>"
                       to "<div></div><div></div><div></div>"

Constraints:
  1 <= n <= 8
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
mvn -q -pl 10-recursion/06-generate-div-tags test
```

---

© PotentialX — https://potentialx.tech
