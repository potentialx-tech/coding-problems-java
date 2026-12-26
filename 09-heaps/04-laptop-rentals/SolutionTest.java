import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void example1() {
        assertEquals(2, s.minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}));
    }

    @Test
    void example2() {
        assertEquals(1, s.minMeetingRooms(new int[][]{{7, 10}, {2, 4}}));
    }

    @Test
    void example3() {
        assertEquals(3, s.minMeetingRooms(new int[][]{{1, 5}, {2, 6}, {3, 7}, {5, 8}}));
    }
}
