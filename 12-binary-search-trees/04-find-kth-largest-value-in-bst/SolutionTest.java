import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = TreeNode.build(3, 1, 4, null, 2);
        assertEquals(1, Solution.kthSmallest(root, 1));
    }

    @Test
    void example2() {
        TreeNode root = TreeNode.build(5, 3, 6, 2, 4, null, null, 1);
        assertEquals(3, Solution.kthSmallest(root, 3));
    }
}
