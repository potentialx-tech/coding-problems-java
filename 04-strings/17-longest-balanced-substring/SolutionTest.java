import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(2, new Solution().longestValidParentheses("(()"));
    }

    @Test
    void example2() {
        assertEquals(4, new Solution().longestValidParentheses(")()())"));
    }

    @Test
    void example3() {
        assertEquals(0, new Solution().longestValidParentheses(""));
    }
}
