package Graph.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Pacific_Atlantic_Water_Flow {

        public List<List<Integer>> pacificAtlantic(int[][] heights) {
            int n = heights.length;
            int m = heights[0].length;
            List<List<Integer>> result = new ArrayList<>();
            boolean[][] pacific = new boolean[n][m];
            boolean[][] atlantic = new boolean[n][m];

            // top to bottom
            for (int i = 0; i < m; i++) {
                dfs(0, i, pacific, heights[0][i], heights);
                dfs(n - 1, i, atlantic, heights[n - 1][i], heights);
            }

            // left to right
            for (int i = 0; i < n; i++) {
                dfs(i, 0, pacific, heights[i][0], heights);
                dfs(i, m - 1, atlantic, heights[i][m - 1], heights);
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (pacific[i][j] && atlantic[i][j]) {
                        result.add(Arrays.asList(i, j));
                    }
                }
            }

            return result;
        }

        public void dfs(int row, int col, boolean[][] vis, int prevHeight, int[][] heights) {
            int n = heights.length;
            int m = heights[0].length;

            if (row < 0 || row >= n || col < 0 || col >= m || vis[row][col] || prevHeight > heights[row][col]) {
                return;
            }

            int currentHeight = heights[row][col];
            vis[row][col] = true;
            dfs(row - 1, col, vis, currentHeight, heights);
            dfs(row, col + 1, vis, currentHeight, heights);
            dfs(row + 1, col, vis, currentHeight, heights);
            dfs(row, col - 1, vis, currentHeight, heights);
        }

	public static void main(String[] args) {

	}
}
