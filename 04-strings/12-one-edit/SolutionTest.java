import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertTrue(new Solution().isOneEditDistance("ab", "acb"));
    }

    @Test
    void example2() {
        assertFalse(new Solution().isOneEditDistance("", ""));
    }

    @Test
    void example3() {
        assertTrue(new Solution().isOneEditDistance("1203", "1213"));
    }
}
