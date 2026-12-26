import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        assertEquals(5, Solution.maxProfit(prices));
    }

    @Test
    void example2() {
        int[] prices = {7, 6, 4, 3, 1};
        assertEquals(0, Solution.maxProfit(prices));
    }
}
