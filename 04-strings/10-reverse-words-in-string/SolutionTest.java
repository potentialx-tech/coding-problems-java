import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals("blue is sky the",
                new Solution().reverseWords("the sky is blue"));
    }

    @Test
    void example2() {
        assertEquals("world hello",
                new Solution().reverseWords("  hello world  "));
    }

    @Test
    void example3() {
        assertEquals("example good a",
                new Solution().reverseWords("a good   example"));
    }
}
