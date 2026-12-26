import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        assertEquals(4, new Solution().search(nums, 9));
    }

    @Test
    void example2() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        assertEquals(-1, new Solution().search(nums, 2));
    }
}
