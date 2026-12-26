# Sort Stack

Stacks 05 - Sort Stack · Level: Medium

```text
You receive a stack of integers. Sort it so that the largest ends up on
top and the smallest at the bottom. You may only use stack operations
(push, pop, peek, isEmpty) and recursion: do not copy the data into an
array or any other structure.

Example 1:
  Input:  stack = [3,1,4,2]   (bottom to top)
  Output: [1,2,3,4]
  Explanation: the 4 ends up on top.

Example 2:
  Input:  stack = [41,3,32,2,11]
  Output: [2,3,11,32,41]
  Explanation: the 2 ends up at the bottom and the 41 on top.

Constraints:
  1 <= stack size <= 100
  -10^9 <= value <= 10^9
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
mvn -q -pl 07-stacks/05-sort-stack test
```

---

© PotentialX — https://potentialx.tech
