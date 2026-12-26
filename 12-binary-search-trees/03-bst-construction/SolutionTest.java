import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = TreeNode.build(5, 3, 6, 2, 4, null, 7);
        root = Solution.deleteNode(root, 3);
        assertEquals("[5,4,6,2,null,null,7]", TreeNode.text(root));
    }

    @Test
    void example2() {
        TreeNode root = TreeNode.build(5, 3, 6, 2, 4, null, 7);
        root = Solution.deleteNode(root, 0);
        assertEquals("[5,3,6,2,4,null,7]", TreeNode.text(root));
    }

    @Test
    void example3() {
        TreeNode root = Solution.deleteNode(TreeNode.build(), 0);
        assertEquals("[]", TreeNode.text(root));
    }
}
