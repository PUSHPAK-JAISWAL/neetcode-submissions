class Solution {
    private static final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] timeGrid = new int[rows][cols];

        for (int[] row : timeGrid) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    timeGrid[r][c] = 0;
                    dfs(grid, timeGrid, r, c, 0);
                }
            }
        }

        int maxTime = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != 0) {
                    if (timeGrid[r][c] == Integer.MAX_VALUE) {
                        return -1;
                    }
                    maxTime = Math.max(maxTime, timeGrid[r][c]);
                }
            }
        }

        return maxTime;
    }

    private void dfs(int[][] grid, int[][] timeGrid, int r, int c, int minute) {
        int rows = grid.length;
        int cols = grid[0].length;
        int nextMinute = minute + 1;

        for (int[] d : directions) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                continue;
            }
            if (grid[nr][nc] == 0 || timeGrid[nr][nc] <= nextMinute) {
                continue;
            }

            timeGrid[nr][nc] = nextMinute;
            dfs(grid, timeGrid, nr, nc, nextMinute);
        }
    }
}