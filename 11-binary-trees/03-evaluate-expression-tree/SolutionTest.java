import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = Solution.build(2, 1, 3, null, null, 0, 1);
        assertTrue(Solution.evaluateTree(root));
    }

    @Test
    void example2() {
        assertFalse(Solution.evaluateTree(Solution.build(0)));
    }
}
