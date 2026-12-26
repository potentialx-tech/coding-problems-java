import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(1, new Solution().thirdMax(new int[]{3, 2, 1}));
    }

    @Test
    void example2() {
        assertEquals(2, new Solution().thirdMax(new int[]{1, 2}));
    }

    @Test
    void example3() {
        assertEquals(1, new Solution().thirdMax(new int[]{2, 2, 3, 1}));
    }
}
