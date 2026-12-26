import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    static char[][] grid(String... rows) {
        char[][] b = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) b[i] = rows[i].toCharArray();
        return b;
    }

    @Test
    void example1() {
        char[][] board = grid("XXXX", "XOOX", "XXOX", "XOXX");
        new Solution().solve(board);
        assertArrayEquals(grid("XXXX", "XXXX", "XXXX", "XOXX"), board);
    }

    @Test
    void example2() {
        char[][] board = grid("X");
        new Solution().solve(board);
        assertArrayEquals(grid("X"), board);
    }
}
