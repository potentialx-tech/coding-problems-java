# Index Equals Value

Searching 07 - Index Equals Value · Level: Hard

```text
You are given an array arr of distinct integers, sorted in
ascending order. Return the smallest index i such that arr[i] == i.
If there is no such index, return -1.

Example 1:
  Input: arr = [-10,-5,0,3,7]
  Output: 3
  Explanation: arr[3] is 3.

Example 2:
  Input: arr = [0,2,5,8,17]
  Output: 0
  Explanation: arr[0] is 0.

Example 3:
  Input: arr = [-10,-5,3,4,7,9]
  Output: -1
  Explanation: no value matches its index.

Constraints:
  1 <= arr.length < 10^4
  -10^9 <= arr[i] <= 10^9
  The values are distinct and in ascending order.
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
mvn -q -pl 05-searching/07-index-equals-value test
```

---

© PotentialX — https://potentialx.tech
