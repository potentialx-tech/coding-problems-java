import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode r = TreeNode.build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(r, 2), q = TreeNode.find(r, 8);
        assertEquals(6, Solution.lowestCommonAncestor(r, p, q).val);
    }

    @Test
    void example2() {
        TreeNode r = TreeNode.build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(r, 2), q = TreeNode.find(r, 4);
        assertEquals(2, Solution.lowestCommonAncestor(r, p, q).val);
    }

    @Test
    void example3() {
        TreeNode r = TreeNode.build(2, 1);
        assertEquals(2, Solution.lowestCommonAncestor(r, r, r.left).val);
    }
}
