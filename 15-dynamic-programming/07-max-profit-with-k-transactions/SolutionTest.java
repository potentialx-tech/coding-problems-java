import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void example1() {
        assertEquals(2, s.maxProfit(2, new int[]{2, 4, 1}));
    }

    @Test
    void example2() {
        assertEquals(7, s.maxProfit(2, new int[]{3, 2, 6, 5, 0, 3}));
    }
}
