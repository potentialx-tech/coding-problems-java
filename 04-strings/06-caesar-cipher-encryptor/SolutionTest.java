import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[] shifts = {3, 5, 9};
        assertEquals("rpl", new Solution().shiftingLetters("abc", shifts));
    }

    @Test
    void example2() {
        int[] shifts = {1, 2, 3};
        assertEquals("gfd", new Solution().shiftingLetters("aaa", shifts));
    }
}
