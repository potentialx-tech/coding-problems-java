import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[] res = Solution.sortArray(new int[]{5, 2, 3, 1});
        assertArrayEquals(new int[]{1, 2, 3, 5}, res);
    }

    @Test
    void example2() {
        int[] res = Solution.sortArray(new int[]{5, 1, 1, 2, 0, 0});
        assertArrayEquals(new int[]{0, 0, 1, 1, 2, 5}, res);
    }
}
