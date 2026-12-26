import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void example1() {
        assertEquals(2, s.nonAttackingQueens(4));
    }

    @Test
    void example2() {
        assertEquals(1, s.nonAttackingQueens(1));
    }

    @Test
    void example3() {
        assertEquals(92, s.nonAttackingQueens(8));
    }
}
