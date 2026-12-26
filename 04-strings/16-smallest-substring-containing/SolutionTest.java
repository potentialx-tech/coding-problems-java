import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals("BANC",
                new Solution().minWindow("ADOBECODEBANC", "ABC"));
    }

    @Test
    void example2() {
        assertEquals("a", new Solution().minWindow("a", "a"));
    }

    @Test
    void example3() {
        assertEquals("", new Solution().minWindow("a", "aa"));
    }
}
