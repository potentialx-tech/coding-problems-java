import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        String r = new Solution().longestPalindrome("babad");
        assertTrue(r.equals("bab") || r.equals("aba"));
    }

    @Test
    void example2() {
        assertEquals("bb", new Solution().longestPalindrome("cbbd"));
    }
}
