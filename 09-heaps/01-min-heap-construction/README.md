# Min Heap Construction

Heaps 01 - Min Heap Construction · Level: Medium

```text
Design the class KthLargest, which receives numbers one at a time and
always knows the k-th largest of all the numbers it has seen (counting
duplicates). Build the heap yourself; do not use PriorityQueue.

- KthLargest(int k, int[] nums) starts with k and the initial numbers.
- int add(int val) adds val and returns the current k-th largest.

Example 1:  k = 3, nums = [4,5,8,2]
  add(3), add(5), add(10), add(9), add(4)  ->  4, 5, 5, 8, 8
  After add(3) the three largest are 8, 5, 4: the third one is 4.
Example 2:  k = 4, nums = [7,7,7,7,8,3]
  add(2), add(10), add(9), add(9)  ->  7, 7, 7, 8

Constraints:
  0 <= nums.length <= 10^4
  1 <= k <= nums.length + 1
  -10^4 <= nums[i], val <= 10^4
  add is called at most 10^4 times.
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
mvn -q -pl 09-heaps/01-min-heap-construction test
```

---

© PotentialX — https://potentialx.tech
