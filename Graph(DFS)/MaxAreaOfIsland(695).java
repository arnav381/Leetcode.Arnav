class Solution {

    int dfs (int i, int j, int[][] grid){

        int m = grid.length;
        int n = grid[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n || grid[i][j] == 0){
            return 0;
        }

        grid[i][j] = 0;
        int area = 1;

        area += dfs (i - 1, j, grid);
        area += dfs (i + 1, j, grid);
        area += dfs (i, j - 1, grid);
        area += dfs (i, j + 1, grid);

        return area;
    }
    
    public int maxAreaOfIsland(int[][] grid) {

        int max = 0;
        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){

                if (grid[i][j] == 1){
                    int area = dfs (i, j, grid);
                    max = Math.max (max, area);
                }
            }
        }

        return max;
    }
}