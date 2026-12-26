import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        String s = "A man, a plan, a canal: Panama";
        assertTrue(Solution.isPalindrome(s));
    }

    @Test
    void example2() {
        assertFalse(Solution.isPalindrome("race a car"));
    }

    @Test
    void example3() {
        assertTrue(Solution.isPalindrome(" "));
    }
}
