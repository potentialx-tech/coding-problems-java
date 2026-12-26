# Find Loop

Linked Lists 08 - Find Loop · Level: Hard

```text
Given the `head` of a linked list, the list may contain a cycle:
instead of pointing to `null`, the last node points to an earlier
node. Return the node where the cycle begins, or `null` if there is
no cycle. `pos` only shows, for the examples, the index of the node
the last one points to; it is not a parameter. Do not modify the list.

Example 1:  head = [3,2,0,-4], pos = 1  ->  node at index 1
  The -4 points back to the 2, so the cycle begins at the 2.
Example 2:  head = [1,2], pos = 0  ->  node at index 0
Example 3:  head = [1], pos = -1  ->  null
  There is no cycle.

Constraints:
  The number of nodes is in the range [0, 10^4].
  -10^5 <= Node.val <= 10^5
  pos is -1 or a valid index in the list.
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
mvn -q -pl 08-linked-lists/08-find-loop test
```

---

© PotentialX — https://potentialx.tech
