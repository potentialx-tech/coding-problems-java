import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        TreeNode a = TreeNode.build(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode t = TreeNode.find(a, 5);
        List<Integer> r = new Solution().distanceK(a, t, 2);
        Collections.sort(r);   // the order does not matter
        assertEquals(List.of(1, 4, 7), r);
    }

    @Test
    void example2() {
        TreeNode b = TreeNode.build(1);
        TreeNode t = TreeNode.find(b, 1);
        List<Integer> r = new Solution().distanceK(b, t, 3);
        assertTrue(r.isEmpty());
    }
}
