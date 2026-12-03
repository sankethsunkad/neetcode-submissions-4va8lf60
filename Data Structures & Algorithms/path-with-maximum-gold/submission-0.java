class Solution {
    int[][] dirs = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
    public int getMaximumGold(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] visited = new int[n][m];
        int res = 0;
        for(int i = 0;i < n;i++) {
            for(int j = 0;j < m;j++) {
                if(grid[i][j] >= 1 && visited[i][j] == 0) {
                    visited[i][j] = 1;
                    res = Math.max(res, helper(grid, i, j, n, m, visited));
                    visited[i][j] = 0;
                }
            }
        }
        return res;
    }

    int helper(int[][] grid, int i, int j, int n, int m, int[][] visited) {
        int res = grid[i][j];
        int check = 0;
        for(int[] d : dirs) {
            int x = i + d[0];
            int y = j + d[1];
            
            if(x >= 0 && y >= 0 && x < n && y < m && visited[x][y] == 0 && grid[x][y] >= 1) {
                visited[x][y] = 1;
                check = Math.max(check, helper(grid, x, y, n, m, visited));
                visited[x][y] = 0;
            }
        }
        return res + check;
    }
}
