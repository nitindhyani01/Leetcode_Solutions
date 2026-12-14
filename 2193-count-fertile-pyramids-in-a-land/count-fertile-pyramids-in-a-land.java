class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + countInverse(grid);
    }
    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                } else if (r == m - 1 || c == 0 || c == n - 1) {
                    dp[r][c] = 1;
                } else {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c], Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]));
                    total += dp[r][c] - 1;
                }
            }
        }
        return total;
    }
    private int countInverse(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                } else if (r == 0 || c == 0 || c == n - 1) {
                    dp[r][c] = 1;
                } else {
                    dp[r][c] = 1 + Math.min(dp[r - 1][c], Math.min(dp[r - 1][c - 1], dp[r - 1][c + 1]));
                    total += dp[r][c] - 1;
                }
            }
        }
        return total;
    }
}