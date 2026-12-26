import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = TreeNode.build(1, 4, 3, 2, 4, 2, 5,
                null, null, null, null, null, null, 4, 6);
        assertEquals(20, Solution.maxSumBST(root));
    }

    @Test
    void example2() {
        TreeNode root = TreeNode.build(4, 3, null, 1, 2);
        assertEquals(2, Solution.maxSumBST(root));
    }

    @Test
    void example3() {
        assertEquals(0, Solution.maxSumBST(TreeNode.build(-4, -2, -5)));
    }
}
