import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = Solution.build(1, 2, 3, 4, 5);
        assertEquals(3, Solution.diameterOfBinaryTree(root));
    }

    @Test
    void example2() {
        TreeNode root = Solution.build(1, 2);
        assertEquals(1, Solution.diameterOfBinaryTree(root));
    }
}
