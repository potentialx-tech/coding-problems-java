import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(6, Solution.maxPathSum(Solution.build(1, 2, 3)));
    }

    @Test
    void example2() {
        TreeNode root = Solution.build(-10, 9, 20, null, null, 15, 7);
        assertEquals(42, Solution.maxPathSum(root));
    }
}
