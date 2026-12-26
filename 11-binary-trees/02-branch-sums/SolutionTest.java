import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode root = Solution.build(1, 2, 3, null, 5);
        assertEquals(List.of("1->2->5", "1->3"),
                Solution.binaryTreePaths(root));
    }

    @Test
    void example2() {
        TreeNode root = Solution.build(1);
        assertEquals(List.of("1"), Solution.binaryTreePaths(root));
    }
}
