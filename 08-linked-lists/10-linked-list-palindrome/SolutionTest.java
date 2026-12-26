import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void example1() {
        assertTrue(s.isPalindrome(Solution.build(1, 2, 2, 1)));
    }

    @Test
    void example2() {
        assertFalse(s.isPalindrome(Solution.build(1, 2)));
    }

    @Test
    void example3() {
        assertTrue(s.isPalindrome(Solution.build(1, 2, 3, 2, 1)));
    }
}
