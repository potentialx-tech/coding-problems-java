import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(10,
                Solution.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}));
    }

    @Test
    void example2() {
        assertEquals(4, Solution.largestRectangleArea(new int[]{2, 4}));
    }
}
