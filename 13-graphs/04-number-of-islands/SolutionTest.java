import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private static char[][] map(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }

    @Test
    void example1() {
        char[][] grid = map("11110", "11010", "11000", "00000");
        assertEquals(1, Solution.numIslands(grid));
    }

    @Test
    void example2() {
        char[][] grid = map("11000", "11000", "00100", "00011");
        assertEquals(3, Solution.numIslands(grid));
    }
}
