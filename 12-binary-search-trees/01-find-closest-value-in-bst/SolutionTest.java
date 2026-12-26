import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = TreeNode.build(4, 2, 5, 1, 3);
        assertEquals(4, Solution.closestValue(root, 3.714286));
    }

    @Test
    void example2() {
        TreeNode root = TreeNode.build(1);
        assertEquals(1, Solution.closestValue(root, 4.428571));
    }

    @Test
    void example3() {
        TreeNode root = TreeNode.build(4, 2, 5, 1, 3);
        assertEquals(3, Solution.closestValue(root, 3.5));
    }
}
