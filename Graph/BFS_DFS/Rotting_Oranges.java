package Graph.BFS_DFS;


import java.util.LinkedList;
import java.util.Queue;

public class Rotting_Oranges {

    class Pair {
        int row, col, time;

        Pair(int r, int c, int t) {
            row = r;
            col = c;
            time = t;
        }
    }

    public int orangesRotting(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        int fc = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.add(new Pair(i, j, 0));
                }
                if (grid[i][j] == 1) {
                    fc++;
                }
            }
        }

        int dRow[] = {-1, 0, 1, 0};
        int dCol[] = {0, 1, 0, -1};
        int rc = 0;
        int maxTime = 0;

        while (!q.isEmpty()) {
            Pair curr = q.poll();
            int currCellRow = curr.row;
            int currCellCol = curr.col;
            int t = curr.time;
            maxTime = Math.max(maxTime,t);

            for (int i = 0; i < 4; i++) {
                int nr = currCellRow + dRow[i];
                int nc = currCellCol + dCol[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1) {
                    grid[nr][nc] = 2;
                    q.add(new Pair(nr, nc, t + 1));
                    rc++;
                }
            }
        }


        return rc == fc ? maxTime : -1;
    }

    public static void main(String[] args) {
        Rotting_Oranges obj = new Rotting_Oranges();

        int[][] grid = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };

        System.out.println("No of Rotten Oranges -> " + obj.orangesRotting(grid));

    }
}
