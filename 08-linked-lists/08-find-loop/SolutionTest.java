import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void example1() {
        String expected = "Cycle starts at index 1";
        ListNode head = Solution.build(1, 3, 2, 0, -4);
        ListNode res = s.detectCycle(head);
        assertEquals(expected, Solution.describe(head, res));
    }

    @Test
    void example2() {
        String expected = "Cycle starts at index 0";
        ListNode head = Solution.build(0, 1, 2);
        ListNode res = s.detectCycle(head);
        assertEquals(expected, Solution.describe(head, res));
    }

    @Test
    void example3() {
        String expected = "No cycle";
        ListNode head = Solution.build(-1, 1);
        ListNode res = s.detectCycle(head);
        assertEquals(expected, Solution.describe(head, res));
    }
}
