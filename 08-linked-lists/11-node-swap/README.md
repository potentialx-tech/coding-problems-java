# Node Swap

Linked Lists 11 - Node Swap · Level: Very Hard

```text
Given the `head` of a linked list, swap every two adjacent nodes
(the 1st with the 2nd, the 3rd with the 4th, and so on) and return
the new head. You must move the nodes, not change their values. If a
node has no partner at the end, it stays in place.

Example 1:  head = [1,2,3,4]  ->  [2,1,4,3]
Example 2:  head = [1]        ->  [1]
  A single node has no partner.
Example 3:  head = [1,2,3]    ->  [2,1,3]

Constraints:
  The number of nodes is in the range [0, 100].
  0 <= Node.val <= 100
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
mvn -q -pl 08-linked-lists/11-node-swap test
```

---

© PotentialX — https://potentialx.tech
