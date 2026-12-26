import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.*;
import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void example1() {
        var e = Solution.edgeList(0, 1, 0, 2, 2, 5, 3, 4, 4, 2);
        var r = s.findSmallestSetOfVertices(6, e);
        assertEquals(Set.of(0, 3), new HashSet<>(r));
    }

    @Test
    void example2() {
        var e = Solution.edgeList(0, 1, 2, 1, 3, 1, 1, 4, 2, 4);
        var r = s.findSmallestSetOfVertices(5, e);
        assertEquals(Set.of(0, 2, 3), new HashSet<>(r));
    }
}
