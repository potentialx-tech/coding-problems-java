import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        int[][] in = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] exp = {{1, 6}, {8, 10}, {15, 18}};
        assertArrayEquals(exp, Solution.merge(in));
    }

    @Test
    void example2() {
        int[][] in = {{1, 4}, {4, 5}};
        int[][] exp = {{1, 5}};
        assertArrayEquals(exp, Solution.merge(in));
    }

    @Test
    void example3() {
        int[][] in = {{4, 7}, {1, 4}};
        int[][] exp = {{1, 7}};
        assertArrayEquals(exp, Solution.merge(in));
    }
}
