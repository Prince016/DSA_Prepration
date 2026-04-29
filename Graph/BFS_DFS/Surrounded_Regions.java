package Graph.BFS_DFS;

public class Surrounded_Regions {


    public void dfs(int r, int c, int[][] vis, char[][] board, int[] dr, int[] dc) {
        vis[r][c] = 1;

        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < 4; i++) {
            int nrow = r + dr[i];
            int ncol = c + dc[i];
            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && board[nrow][ncol] == 'O' && vis[nrow][ncol] == 0) {
                dfs(nrow, ncol, vis, board, dr, dc);
            }
        }
    }


    public void solve(char[][] board) {

        int n = board.length;
        int m = board[0].length;

        if (m == 0) return;
        int[][] vis = new int[n][m];

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        for (int i = 0; i < m; i++) {
            if (board[0][i] == 'O' && vis[0][i] == 0) dfs(0, i, vis, board, dr, dc);
            if (board[n - 1][i] == 'O' && vis[n-1][i] == 0) dfs(n - 1, i, vis, board, dr, dc);
        }

        for (int i = 0; i < n; i++) {
            if (board[i][0] == 'O' && vis[i][0] == 0) dfs(i, 0, vis, board, dr, dc);
            if (board[i][m - 1] == 'O' && vis[i][m-1] == 0) dfs(i, m - 1, vis, board, dr, dc);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == 'O' && vis[i][j] == 0) board[i][j] = 'X';
            }
        }
    }


    public static void main(String[] args) {

        Surrounded_Regions obj = new Surrounded_Regions();
        char[][] mat = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'O', 'X', 'X'},
                {'X', 'X', 'O', 'O'}
        };

        obj.solve(mat);

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}
