# Lowest Common Manager

Recursion 08 - Lowest Common Manager · Level: Hard

```text
A company is described as a tree: each person has a list of
direct reports, and the CEO is at the root. Given the root and
two people in the company, return their lowest common manager:
the person farthest from the root who has both of them on their
team, directly or indirectly. A person counts as part of their
own team.

Org chart for the examples:
  A -> B, C     B -> D, E     C -> F, G     D -> H, I

Example 1:  reportOne = E, reportTwo = I  ->  B
  I is under D, and both D and E report to B.
Example 2:  reportOne = H, reportTwo = G  ->  A
  They only meet at the root.
Example 3:  reportOne = D, reportTwo = H  ->  D
  H reports to D, and D is on their own team.

Constraints:
  2 <= number of people <= 10^5
  reportOne and reportTwo are different people in the company.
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
mvn -q -pl 10-recursion/08-lowest-common-manager test
```

---

© PotentialX — https://potentialx.tech
