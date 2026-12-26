import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[][] prereqs = {{1, 0}};
        assertTrue(Solution.canFinish(2, prereqs));
    }

    @Test
    void example2() {
        int[][] prereqs = {{1, 0}, {0, 1}};
        assertFalse(Solution.canFinish(2, prereqs));
    }
}
