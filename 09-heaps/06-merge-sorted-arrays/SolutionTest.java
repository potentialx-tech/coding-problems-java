import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void example1() {
        ListNode[] lists = {
            Solution.build(1, 4, 5),
            Solution.build(1, 3, 4),
            Solution.build(2, 6)
        };
        String got = Solution.show(s.mergeKLists(lists));
        assertEquals("[1, 1, 2, 3, 4, 4, 5, 6]", got);
    }

    @Test
    void example2() {
        ListNode[] lists = {};
        assertEquals("[]", Solution.show(s.mergeKLists(lists)));
    }

    @Test
    void example3() {
        ListNode[] lists = {Solution.build()};
        assertEquals("[]", Solution.show(s.mergeKLists(lists)));
    }
}
