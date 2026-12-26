import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(0, new Solution().firstUniqChar("coding"));
    }

    @Test
    void example2() {
        assertEquals(2, new Solution().firstUniqChar("lovelycode"));
    }

    @Test
    void example3() {
        assertEquals(-1, new Solution().firstUniqChar("aabb"));
    }
}
