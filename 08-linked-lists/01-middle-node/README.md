# Middle Node

Linked Lists 01 - Middle Node · Level: Easy

```text
You receive the `head` of a singly linked list. Return the node that is
in the middle of the list. If there are two middle nodes, return the
second one.

Example 1:  head = [1,2,3,4,5]    ->  [3,4,5]
  The middle node is 3.
Example 2:  head = [1,2,3,4,5,6]  ->  [4,5,6]
  There are two middle nodes, 3 and 4; return the second one.

Constraints:
  The number of nodes is in the range [1, 100].
  1 <= Node.val <= 100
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
mvn -q -pl 08-linked-lists/01-middle-node test
```

---

© PotentialX — https://potentialx.tech
