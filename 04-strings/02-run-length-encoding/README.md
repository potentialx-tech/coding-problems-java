# Run-Length Encoding

Strings 02 - Run-Length Encoding · Level: Easy

```text
You get an array of characters chars. Compress it inside the same
array: each group of equal consecutive characters is written as
the character and, if the group has more than one, its size,
with one digit per cell. Return the new length. You may only
use constant extra memory.

Example 1:  chars = ["a","a","b","b","c","c","c"]
            -> 6, starts with ["a","2","b","2","c","3"]
Example 2:  chars = ["a"]
            -> 1, stays ["a"]
Example 3:  chars = ["a", then twelve times "b"]
            -> 4, starts with ["a","b","1","2"]

Constraints:
  1 <= chars.length <= 2000
  chars[i] is a letter, a digit or a symbol.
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
mvn -q -pl 04-strings/02-run-length-encoding test
```

---

© PotentialX — https://potentialx.tech
