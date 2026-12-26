import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = TreeNode.build(1, null, 2, 3);
        assertEquals(List.of(1, 3, 2), Solution.inorderTraversal(root));
    }

    @Test
    void example2() {
        TreeNode root = TreeNode.build();
        assertEquals(List.of(), Solution.inorderTraversal(root));
    }

    @Test
    void example3() {
        TreeNode root = TreeNode.build(4, 2, 6, 1, 3, 5, 7);
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6, 7);
        assertEquals(expected, Solution.inorderTraversal(root));
    }
}
