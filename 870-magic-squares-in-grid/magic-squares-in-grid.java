class Solution {
    public int numMagicSquaresInside(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        for (int i = 0; i <= m - 3; i++) {
            for (int j = 0; j <= n - 3; j++) {

                if (isMagic(grid, i, j)) {
                    count++;
                }
            }
        }

        return count;
    }

    public boolean isMagic(int[][] grid, int r, int c) {

        boolean[] seen = new boolean[10];

        for (int i = r; i < r + 3; i++) {
            for (int j = c; j < c + 3; j++) {

                int num = grid[i][j];

                if (num < 1 || num > 9 || seen[num]) {
                    return false;
                }

                seen[num] = true;
            }
        }

        // Check rows
        for (int i = r; i < r + 3; i++) {

            int sum = 0;

            for (int j = c; j < c + 3; j++) {
                sum += grid[i][j];
            }

            if (sum != 15) {
                return false;
            }
        }

        // Check columns
        for (int j = c; j < c + 3; j++) {

            int sum = 0;

            for (int i = r; i < r + 3; i++) {
                sum += grid[i][j];
            }

            if (sum != 15) {
                return false;
            }
        }

        // Check diagonals
        int diagonal1 = grid[r][c]
                      + grid[r + 1][c + 1]
                      + grid[r + 2][c + 2];

        int diagonal2 = grid[r][c + 2]
                      + grid[r + 1][c + 1]
                      + grid[r + 2][c];

        return diagonal1 == 15 && diagonal2 == 15;
    }
}