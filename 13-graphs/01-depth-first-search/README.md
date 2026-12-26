# Depth-first Search

Graphs 01 - Depth-first Search · Level: Easy

```text
You get the root of a tree where each node can have any number
of children. Return the values of its nodes in preorder: first
the node, then each of its children from left to right, with its
whole subtree done before moving on to the next child.

The tree comes in level order; each group of children ends with a null.

Example 1:  root = [1,null,3,2,4,null,5,6]
            ->  [1,3,5,6,2,4]
  Explanation: 1 has children 3, 2 and 4; 3 has children 5 and 6.

Example 2:  root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,
                    null,null,11,null,12,null,13,null,null,14]
            ->  [1,2,3,6,7,11,14,4,8,12,5,9,13,10]

Constraints:
  The number of nodes is in the range [0, 10^4].
  0 <= Node.val <= 10^4
  The height of the tree is at most 1000.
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
mvn -q -pl 13-graphs/01-depth-first-search test
```

---

© PotentialX — https://potentialx.tech
