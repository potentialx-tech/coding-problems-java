import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(2, Solution.reversePairs(new int[]{1, 3, 2, 3, 1}));
    }

    @Test
    void example2() {
        assertEquals(3, Solution.reversePairs(new int[]{2, 4, 3, 5, 1}));
    }
}
