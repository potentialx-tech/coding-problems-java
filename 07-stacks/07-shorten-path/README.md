# Shorten Path

Stacks 07 - Shorten Path · Level: Hard

```text
You get path, an absolute Unix-style path. Return its shortest
form. A "." is the current folder, ".." goes up to the parent folder,
and several "/" in a row count as one. Any other name, like "...",
is a regular folder. The answer starts with "/", separates folders
with a single "/" and does not end with "/" (except the root).

Example 1:
  Input: path = "/home//foo/"
  Output: "/home/foo"
  Explanation: the double slash and the trailing one are extra.

Example 2:
  Input: path = "/home/user/Documents/../Pictures"
  Output: "/home/user/Pictures"
  Explanation: the ".." cancels Documents.

Example 3:
  Input: path = "/../"
  Output: "/"
  Explanation: from the root there is nowhere to go up.

Constraints:
  1 <= path.length <= 3000
  path has letters, digits, ".", "/" and "_".
  path is a valid absolute path.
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
mvn -q -pl 07-stacks/07-shorten-path test
```

---

© PotentialX — https://potentialx.tech
