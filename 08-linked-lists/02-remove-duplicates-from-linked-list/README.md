# Remove Duplicates From Linked List

Linked Lists 02 - Remove Duplicates From Linked List · Level: Easy

```text
Given the head of a linked list sorted in ascending order,
delete all duplicates so that each value appears only once.
Return the resulting list, which must still be sorted.

Example 1:  head = [1,1,2]      ->  [1,2]
  The second 1 is removed.
Example 2:  head = [1,1,2,3,3]  ->  [1,2,3]
  One 1 and one 3 are removed.

Constraints:
  The number of nodes is in the range [0, 300].
  -100 <= Node.val <= 100
  The list is sorted in ascending order.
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
mvn -q -pl 08-linked-lists/02-remove-duplicates-from-linked-list test
```

---

© PotentialX — https://potentialx.tech
