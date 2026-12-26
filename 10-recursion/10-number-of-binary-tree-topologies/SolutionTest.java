import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals(1, new Solution().numberOfBinaryTreeTopologies(1));
    }

    @Test
    void example2() {
        assertEquals(5, new Solution().numberOfBinaryTreeTopologies(3));
    }

    @Test
    void example3() {
        assertEquals(14, new Solution().numberOfBinaryTreeTopologies(4));
    }
}
