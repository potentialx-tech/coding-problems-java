# Laptop Rentals

Heaps 04 - Laptop Rentals · Level: Hard

```text
You are given an array intervals where intervals[i] = [start, end] is
the schedule of one meeting. Return the minimum number of rooms needed
so that every meeting can take place. A room that frees up at time t
can be used by a meeting that starts at time t.

Example 1:  intervals = [[0,30],[5,10],[15,20]]  ->  2
  [5,10] and [15,20] can share a room; [0,30] needs its own.
Example 2:  intervals = [[7,10],[2,4]]  ->  1
Example 3:  intervals = [[1,5],[2,6],[3,7],[5,8]]  ->  3
  [5,8] uses the room that [1,5] frees up.

Constraints:
  1 <= intervals.length <= 10^4
  0 <= start < end <= 10^6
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
mvn -q -pl 09-heaps/04-laptop-rentals test
```

---

© PotentialX — https://potentialx.tech
