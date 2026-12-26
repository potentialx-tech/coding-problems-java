import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(4, Solution.search(nums, 0));
    }

    @Test
    void example2() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(-1, Solution.search(nums, 3));
    }

    @Test
    void example3() {
        int[] nums = {1};
        assertEquals(-1, Solution.search(nums, 0));
    }
}
