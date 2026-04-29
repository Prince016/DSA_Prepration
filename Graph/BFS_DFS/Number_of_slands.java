package Graph.BFS_DFS;

import java.util.LinkedList;
import java.util.Queue;

public class Number_of_slands {


    public void bfs(int r, int c, char[][] grid, int[][] vis, int[] dr, int[] dc) {

        vis[r][c] = 1;
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r, c});

        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];

            for (int i = 0; i < 4; i++) {

                int nr = row + dr[i];
                int nc = col + dc[i];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && vis[nr][nc] == 0 && grid[nr][nc] == '1') {
                    q.add(new int[]{nr, nc});
                    bfs(nr, nc, grid, vis, dr, dc);
                }
            }
        }

    }


    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1' && vis[i][j] == 0) {
                    count++;
                    bfs(i, j, grid, vis, dr, dc);
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Number_of_slands obj = new Number_of_slands();

        char[][] grid = {
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        };

        System.out.println("Result ->" + obj.numIslands(grid));

    }
}
