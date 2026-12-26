import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        String s = "abcabcbb";
        assertEquals(3, Solution.lengthOfLongestSubstring(s));
    }

    @Test
    void example2() {
        String s = "bbbbb";
        assertEquals(1, Solution.lengthOfLongestSubstring(s));
    }

    @Test
    void example3() {
        String s = "pwwkew";
        assertEquals(3, Solution.lengthOfLongestSubstring(s));
    }
}
