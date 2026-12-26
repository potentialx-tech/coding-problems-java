# Merge Linked Lists

Linked Lists 07 - Merge Linked Lists · Level: Hard

```text
You receive the heads `list1` and `list2` of two linked lists, each
sorted in ascending order. Merge them into a single sorted list,
reusing their nodes, and return the head of the merged list.

Example 1:  list1 = [1,2,4], list2 = [1,3,4]  ->  [1,1,2,3,4,4]
Example 2:  list1 = [], list2 = []  ->  []
Example 3:  list1 = [], list2 = [0]  ->  [0]

Constraints:
  The number of nodes in each list is in the range [0, 50].
  -100 <= Node.val <= 100
  Both lists are sorted in ascending order.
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
mvn -q -pl 08-linked-lists/07-merge-linked-lists test
```

---

© PotentialX — https://potentialx.tech
