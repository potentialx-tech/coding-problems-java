public class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int best = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    best = Math.max(best, area(grid, r, c));
                }
            }
        }
        return best;
    }

    private int area(int[][] grid, int r, int c) {
        // base cases: outside the grid, or water
        if (r < 0 || r >= grid.length) return 0;
        if (c < 0 || c >= grid[0].length) return 0;
        if (grid[r][c] != 1) return 0;
        grid[r][c] = 0;   // sink it so it never counts twice
        return 1 + area(grid, r + 1, c) + area(grid, r - 1, c)
                 + area(grid, r, c + 1) + area(grid, r, c - 1);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] one = {
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,1,1,0,1,0,0,0,0,0,0,0,0},
            {0,1,0,0,1,1,0,0,1,0,1,0,0},
            {0,1,0,0,1,1,0,0,1,1,1,0,0},
            {0,0,0,0,0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,1,1,0,0,0,0}
        };
        int[][] two = {{0,0,0,0,0,0,0,0}};
        int[][] three = {{1,1,0},{1,0,0},{0,0,1}};
        System.out.println(s.maxAreaOfIsland(one));
        System.out.println(s.maxAreaOfIsland(two));
        System.out.println(s.maxAreaOfIsland(three));
    }
}
