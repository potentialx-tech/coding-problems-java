import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[] arr = {-10, -5, 0, 3, 7};
        assertEquals(3, new Solution().fixedPoint(arr));
    }

    @Test
    void example2() {
        int[] arr = {0, 2, 5, 8, 17};
        assertEquals(0, new Solution().fixedPoint(arr));
    }

    @Test
    void example3() {
        int[] arr = {-10, -5, 3, 4, 7, 9};
        assertEquals(-1, new Solution().fixedPoint(arr));
    }
}
