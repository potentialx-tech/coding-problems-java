# Merging Linked Lists

Linked Lists 05 - Merging Linked Lists · Level: Medium

```text
Given the heads `headA` and `headB` of two linked lists, the lists
may share the same nodes from a certain node until the end. Return
the first shared node, or `null` if they share no node at all.
The lists have no cycles and must not be modified.

Example 1:  A = [4,1,8,4,5], B = [5,6,1,8,4,5]  ->  node with value 8
  Both lists share the nodes 8 -> 4 -> 5.
Example 2:  A = [1,9,1,2,4], B = [3,2,4]  ->  node with value 2
Example 3:  A = [2,6,4], B = [1,5]  ->  null
  The lists share no node.

Constraints:
  1 <= length of A, length of B <= 3 * 10^4
  1 <= Node.val <= 10^5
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
mvn -q -pl 08-linked-lists/05-merging-linked-lists test
```

---

© PotentialX — https://potentialx.tech
