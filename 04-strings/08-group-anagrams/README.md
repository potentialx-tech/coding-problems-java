# Group Anagrams

Strings 08 - Group Anagrams · Level: Medium

```text
Given an array of strings strs, group the anagrams together: words
made of the same letters in a different order. You may return the
groups in any order.

Example 1:  strs = ["eat","tea","tan","ate","nat","bat"]
            ->  [["bat"],["nat","tan"],["ate","eat","tea"]]
Example 2:  strs = [""]   ->  [[""]]
Example 3:  strs = ["a"]  ->  [["a"]]

Constraints:
  1 <= strs.length <= 10^4
  0 <= strs[i].length <= 100,  lowercase English letters only.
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
mvn -q -pl 04-strings/08-group-anagrams test
```

---

© PotentialX — https://potentialx.tech
