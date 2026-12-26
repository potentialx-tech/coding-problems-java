# Min Max Stack Construction

Stacks 02 - Min Max Stack Construction · Level: Medium

```text
Design a stack MinStack with these operations, all in O(1) time:
  push(val): pushes val onto the stack.
  pop():     removes the element on top.
  top():     returns the element on top.
  getMin():  returns the smallest value in the whole stack.

Example 1:
  Operations: push(-2), push(0), push(-3), getMin(), pop(), top(),
              getMin()
  Output:     -3, 0, -2
  Explanation: with -2, 0 and -3 the minimum is -3; after popping the -3,
  0 is on top and the minimum is back to -2.

Constraints:
  -2^31 <= val <= 2^31 - 1
  pop, top and getMin are only called on a non-empty stack.
  There are at most 3 * 10^4 calls in total.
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
mvn -q -pl 07-stacks/02-min-max-stack-construction test
```

---

© PotentialX — https://potentialx.tech
