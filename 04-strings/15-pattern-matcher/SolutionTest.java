import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertTrue(new Solution()
                .wordPatternMatch("abab", "redblueredblue"));
    }

    @Test
    void example2() {
        assertTrue(new Solution()
                .wordPatternMatch("aaaa", "asdasdasdasd"));
    }

    @Test
    void example3() {
        assertFalse(new Solution()
                .wordPatternMatch("aabb", "xyzabcxzyabc"));
    }
}
