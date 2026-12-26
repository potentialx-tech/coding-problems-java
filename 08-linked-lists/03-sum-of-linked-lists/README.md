# Sum Of Linked Lists

Linked Lists 03 - Sum Of Linked Lists · Level: Medium

```text
You get two non-empty linked lists, `l1` and `l2`, that represent two
non-negative integers. Each node holds a single digit and the digits
are stored in reverse order: the head is the ones place. Return the
sum of the two numbers as a list in the same format.

Example 1:  l1 = [2,4,3], l2 = [5,6,4]  ->  [7,0,8]
  342 + 465 = 807.
Example 2:  l1 = [0], l2 = [0]  ->  [0]
Example 3:  l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]  ->  [8,9,9,9,0,0,0,1]
  9999999 + 9999 = 10009998.

Constraints:
  The number of nodes in each list is in the range [1, 100].
  0 <= Node.val <= 9
  No list has leading zeros, except the number 0 itself.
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
mvn -q -pl 08-linked-lists/03-sum-of-linked-lists test
```

---

© PotentialX — https://potentialx.tech
