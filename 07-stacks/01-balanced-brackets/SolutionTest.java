import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertTrue(Solution.isValid("()"));
    }

    @Test
    void example2() {
        assertTrue(Solution.isValid("()[]{}"));
    }

    @Test
    void example3() {
        assertFalse(Solution.isValid("(]"));
    }
}
