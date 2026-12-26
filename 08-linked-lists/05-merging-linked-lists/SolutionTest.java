import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        ListNode shared = Solution.build(null, 8, 4, 5);
        ListNode a = Solution.build(shared, 4, 1);
        ListNode b = Solution.build(shared, 5, 6, 1);
        assertSame(shared, Solution.getIntersectionNode(a, b));
    }

    @Test
    void example2() {
        ListNode shared = Solution.build(null, 2, 4);
        ListNode a = Solution.build(shared, 1, 9, 1);
        ListNode b = Solution.build(shared, 3);
        assertSame(shared, Solution.getIntersectionNode(a, b));
    }

    @Test
    void example3() {
        ListNode a = Solution.build(null, 2, 6, 4);
        ListNode b = Solution.build(null, 1, 5);
        assertNull(Solution.getIntersectionNode(a, b));
    }
}
