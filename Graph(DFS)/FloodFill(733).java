class Solution {

    void dfs (int i, int j, int[][] image, int color, int oldColor){

        int m = image.length;
        int n = image[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n || image[i][j] != oldColor){
            return;
        }

        image[i][j] = color;

        dfs (i - 1, j, image , color, oldColor);
        dfs (i + 1, j, image , color, oldColor);
        dfs (i, j - 1, image , color, oldColor);
        dfs (i, j + 1, image , color, oldColor);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int oldColor = image[sr][sc];

        if (oldColor == color){
            return image;
        }

        dfs (sr, sc, image, color, oldColor);
        return image;
    }
}