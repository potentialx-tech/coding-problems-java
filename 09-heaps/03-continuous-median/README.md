# Continuous Median

Heaps 03 - Continuous Median · Level: Hard

```text
Design the class `MedianFinder`, which receives integers one by one
and at any moment can return the median of all of them so far. The
median is the middle value of the sorted list; if the count is even,
it is the average of the two middle values.

- `void addNum(int num)` adds a number.
- `double findMedian()` returns the current median.

Example 1:  addNum(1), addNum(2), findMedian(), addNum(3), findMedian()
  ->  1.5, 2.0
  With [1,2] the median is (1 + 2) / 2; with [1,2,3] it is 2.
Example 2:  addNum(5), addNum(15), addNum(1), addNum(3), with findMedian()
  after each one  ->  5.0, 10.0, 5.0, 4.0

Constraints:
  -10^5 <= num <= 10^5
  There is always at least one number before findMedian is called.
  At most 5 * 10^4 calls in total.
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
mvn -q -pl 09-heaps/03-continuous-median test
```

---

© PotentialX — https://potentialx.tech
