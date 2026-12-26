import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.*;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        var net = Solution.edges(0, 1, 1, 2, 2, 0, 1, 3);
        var r = new Solution().criticalConnections(4, net);
        assertEquals(1, r.size());
        assertEquals(Set.of(1, 3), new HashSet<>(r.get(0)));
    }

    @Test
    void example2() {
        var net = Solution.edges(0, 1);
        var r = new Solution().criticalConnections(2, net);
        assertEquals(1, r.size());
        assertEquals(Set.of(0, 1), new HashSet<>(r.get(0)));
    }
}
