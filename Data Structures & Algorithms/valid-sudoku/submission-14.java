class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] squares = new boolean[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.')
                    continue;

                int num = Integer.valueOf(board[r][c] - '1');
                int boardIdx = (r / 3) * 3 + c / 3;
                if (rows[r][num] || cols[c][num] || squares[num][boardIdx])
                    return false;
                
                rows[r][num] = cols[c][num] = squares[num][boardIdx] = true;
            }
        }

        return true;
    }
}
