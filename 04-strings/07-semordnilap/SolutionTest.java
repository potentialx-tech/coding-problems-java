import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        String[] words = {"cd", "ac", "dc", "ca", "zz"};
        assertEquals(2, new Solution().maximumNumberOfStringPairs(words));
    }

    @Test
    void example2() {
        String[] words = {"ab", "ba", "cc"};
        assertEquals(1, new Solution().maximumNumberOfStringPairs(words));
    }

    @Test
    void example3() {
        String[] words = {"aa", "ab"};
        assertEquals(0, new Solution().maximumNumberOfStringPairs(words));
    }
}
