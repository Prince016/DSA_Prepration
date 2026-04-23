package Graph.BFS_DFS;

import java.util.LinkedList;
import java.util.Queue;

public class _01_Matrix {


    public int[][] updateMatrix(int[][] mat) {
        int rl = mat.length;
        int cl = mat[0].length;

        int vis[][] = new int[rl][cl];
        int dis[][] = new int[rl][cl];

        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < rl; i++) {
            for (int j = 0; j < cl; j++) {
                if (mat[i][j] == 0) {
                    q.add(new int[]{i, j, 0});
                    vis[i][j] = 1;
                } else {
                    vis[i][j] = 0;
                }
            }
        }

        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};

        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];
            int steps = cell[2];

            dis[row][col] = steps;

            for (int i = 0; i < 4; i++) {
                int nrow = row + drow[i];
                int ncol = col + dcol[i];

                if (nrow >= 0 && nrow < rl && ncol >= 0 && ncol < cl && vis[nrow][ncol] == 0) {
                    vis[nrow][ncol] = 1;
                    q.add(new int[]{nrow, ncol, steps + 1});
                }
            }
        }

        return dis;
    }

    public static void main(String[] args) {
        _01_Matrix obj = new _01_Matrix();

        int[][] matrix = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        };

        int[][] ans = obj.updateMatrix(matrix);

        // Print the result
        for (int[] row : ans) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}
