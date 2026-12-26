import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertArrayEquals(new int[]{0, 1, 9, 16, 100},
                new Solution().sortedSquares(new int[]{-4, -1, 0, 3, 10}));
    }

    @Test
    void example2() {
        assertArrayEquals(new int[]{4, 9, 9, 49, 121},
                new Solution().sortedSquares(new int[]{-7, -3, 2, 3, 11}));
    }
}
