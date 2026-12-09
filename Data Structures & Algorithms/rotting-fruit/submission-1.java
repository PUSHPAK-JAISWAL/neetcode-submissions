class Solution {
    private static final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    dfs(grid, r, c, 2);
                }
            }
        }

        int maxTime = 2; // Offset by 2 so an empty grid returns 0
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 1) return -1;
                maxTime = Math.max(maxTime, cell);
            }
        }

        return maxTime - 2;
    }

    private void dfs(int[][] grid, int r, int c, int minutes) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return;
        if (grid[r][c] == 0) return;
        if (grid[r][c] > 1 && grid[r][c] < minutes) return;

        grid[r][c] = minutes;

        for (int[] d : directions) {
            dfs(grid, r + d[0], c + d[1], minutes + 1);
        }
    }
}