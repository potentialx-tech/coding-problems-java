import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = Solution.build(1, 2, 2, 3, 4, 4, 3);
        assertTrue(Solution.isSymmetric(root));
    }

    @Test
    void example2() {
        TreeNode root = Solution.build(1, 2, 2, null, 3, null, 3);
        assertFalse(Solution.isSymmetric(root));
    }
}
