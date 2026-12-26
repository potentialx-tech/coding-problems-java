import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = TreeNode.build(1, 3, null, null, 2);
        Solution.recoverTree(root);
        assertEquals("[3,1,null,null,2]", TreeNode.serialize(root));
    }

    @Test
    void example2() {
        TreeNode root = TreeNode.build(3, 1, 4, null, null, 2);
        Solution.recoverTree(root);
        assertEquals("[2,1,4,null,null,3]", TreeNode.serialize(root));
    }
}
