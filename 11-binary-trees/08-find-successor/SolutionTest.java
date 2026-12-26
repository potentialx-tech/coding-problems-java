import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode a = Solution.build(2, 1, 3);
        TreeNode res = Solution.inorderSuccessor(Solution.find(a, 1));
        assertEquals(2, res.val);
    }

    @Test
    void example2() {
        TreeNode b = Solution.build(5, 3, 6, 2, 4, null, null, 1);
        assertNull(Solution.inorderSuccessor(Solution.find(b, 6)));
    }

    @Test
    void example3() {
        TreeNode b = Solution.build(5, 3, 6, 2, 4, null, null, 1);
        TreeNode res = Solution.inorderSuccessor(Solution.find(b, 4));
        assertEquals(5, res.val);
    }
}
