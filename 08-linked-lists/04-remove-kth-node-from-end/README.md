# Remove Kth Node From End

Linked Lists 04 - Remove Kth Node From End · Level: Medium

```text
You receive the `head` of a linked list and an integer `n`. Delete the
node that is in position `n` counting from the end, and return the head
of the list.

Example 1:  head = [1,2,3,4,5], n = 2  ->  [1,2,3,5]
  The second node from the end is 4.
Example 2:  head = [1], n = 1  ->  []
  The only node is deleted.
Example 3:  head = [1,2], n = 1  ->  [1]

Constraints:
  The number of nodes is sz, with 1 <= sz <= 30.
  0 <= Node.val <= 100
  1 <= n <= sz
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
mvn -q -pl 08-linked-lists/04-remove-kth-node-from-end test
```

---

© PotentialX — https://potentialx.tech
