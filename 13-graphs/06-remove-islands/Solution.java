public class Solution {
    public void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;
        for (int r = 0; r < rows; r++) {        // edge columns
            protect(board, r, 0);
            protect(board, r, cols - 1);
        }
        for (int c = 0; c < cols; c++) {        // edge rows
            protect(board, 0, c);
            protect(board, rows - 1, c);
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') board[r][c] = 'X';      // surrounded
                else if (board[r][c] == '#') board[r][c] = 'O'; // survives
            }
        }
    }

    private void protect(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length) return;
        if (c < 0 || c >= board[0].length) return;
        if (board[r][c] != 'O') return;
        board[r][c] = '#';    // visited, and safe
        protect(board, r + 1, c);
        protect(board, r - 1, c);
        protect(board, r, c + 1);
        protect(board, r, c - 1);
    }

    static void print(char[][] board) {
        for (char[] row : board) System.out.println(new String(row));
        System.out.println();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        char[][] one = {
            "XXXX".toCharArray(),
            "XOOX".toCharArray(),
            "XXOX".toCharArray(),
            "XOXX".toCharArray()
        };
        char[][] two = {"X".toCharArray()};
        s.solve(one);
        s.solve(two);
        print(one);
        print(two);
    }
}
