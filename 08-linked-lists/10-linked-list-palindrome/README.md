# Linked List Palindrome

Linked Lists 10 - Linked List Palindrome · Level: Very Hard

```text
You receive the `head` of a linked list. Return `true` if its
values read the same from start to end as from end to start, and
`false` otherwise. Try to do it in O(n) time and O(1) extra
memory.

Example 1:  head = [1,2,2,1]    ->  true
Example 2:  head = [1,2]        ->  false
Example 3:  head = [1,2,3,2,1]  ->  true
  With odd length, the 3 in the middle does not get in the way.

Constraints:
  The number of nodes is in the range [1, 10^5].
  0 <= Node.val <= 9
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
mvn -q -pl 08-linked-lists/10-linked-list-palindrome test
```

---

© PotentialX — https://potentialx.tech
