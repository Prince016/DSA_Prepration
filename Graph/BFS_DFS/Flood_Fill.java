package Graph.BFS_DFS;

public class Flood_Fill {

    public void dfs(int[][] image, int row, int col, int newColor, int[][] ans, int[] delRow, int[] delCol, int iniColor) {

        ans[row][col] = newColor;
        int n = image.length;
        int m = image[0].length;

        for (int i = 0; i < 4; i++) {
            int newRow = row + delRow[i];
            int newCol = col + delCol[i];
            if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < m && image[newRow][newCol] == iniColor && ans[newRow][newCol] != newColor) {
                dfs(image, newRow, newCol, newColor, ans, delRow, delCol, iniColor);
            }
        }
    }


    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int[][] ans = image;
        int iniColor = image[sr][sc];
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};
        dfs(image, sr, sc, color, ans, delRow, delCol, iniColor);

        return ans;
    }


    public static void main(String[] args) {

        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };

        Flood_Fill obj = new Flood_Fill();
        int[][] ans = obj.floodFill(image, 1, 1, 2);

        // Print the result
        for (int[] row : ans) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }

    }
}
