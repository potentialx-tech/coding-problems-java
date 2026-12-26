# LRU Cache

Linked Lists 09 - LRU Cache · Level: Very Hard

```text
Design a cache with a fixed capacity and the operations get(key) and
put(key, value). When it is full, put evicts the least recently used
key. get returns -1 if the key does not exist. Both run in O(1).

Example:  LRUCache(2)
  put(1,1)  put(2,2)  get(1) -> 1  put(3,3)  get(2) -> -1
  put(4,4)  get(1) -> -1  get(3) -> 3  get(4) -> 4

Constraints:
  1 <= capacity <= 3000
  0 <= key <= 10^4,  0 <= value <= 10^5
  At most 2 * 10^5 calls to get and put.
```

## Files

- [`LRUCache.java`](LRUCache.java)
- [`LRUCacheTest.java`](LRUCacheTest.java)
- [`Main.java`](Main.java)

## How to run

```bash
# the main from the video
javac -d out LRUCache.java Main.java
java -cp out Main

# the tests (from the repo root)
mvn -q -pl 08-linked-lists/09-lru-cache test
```

---

© PotentialX — https://potentialx.tech
