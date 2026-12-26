import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertFalse(new Solution().canConstruct("a", "b"));
    }

    @Test
    void example2() {
        assertFalse(new Solution().canConstruct("aa", "ab"));
    }

    @Test
    void example3() {
        assertTrue(new Solution().canConstruct("aa", "aab"));
    }
}
