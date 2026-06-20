package DP._2D_3D_DP_on_Grid;

import java.util.Arrays;

public class Grid_Unique_Paths_II {

	// -----------------> using Memorization <---------------
	public int func(int[][] dp, int[][] obstacleGrid, int i, int j) {
		if (i < 0 || j < 0 || obstacleGrid[i][j] == 1)
			return 0;
		else if (i == 0 && j == 0)
			return 1;

		if (dp[i][j] != -1)
			return dp[i][j];

		int up = func(dp, obstacleGrid, i - 1, j);
		int left = func(dp, obstacleGrid, i, j - 1);
		return dp[i][j] = up + left;

	}

	public int uniquePathsWithObstacles(int[][] obstacleGrid) {
		int m = obstacleGrid.length;
		int n = obstacleGrid[0].length;
		int[][] dp = new int[m][n];
		for (int[] arr : dp) {
			Arrays.fill(arr, -1);
		}
		return func(dp, obstacleGrid, m - 1, n - 1);
	}

	// -----------------> using Tabulation <---------------

	public int func_Tabu(int[][] dp, int[][] obstacleGrid, int m, int n) {
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (obstacleGrid[i][j] == 1) {
					dp[i][j] = 0;
					continue;
				}
				if (i == 0 && j == 0) {
					dp[i][j] = 1;
					continue;
				}

				int up = 0, left = 0;
				if (i > 0)
					up = dp[i - 1][j];
				if (j > 0)
					left = dp[i][j - 1];

				dp[i][j] = up + left;
			}
		}
		return dp[m - 1][n - 1];
	}

	public int uniquePathsWithObstacles_Tabu(int[][] obstacleGrid) {
		int m = obstacleGrid.length;
		int n = obstacleGrid[0].length;
		int[][] dp = new int[m][n];
		for (int[] arr : dp) {
			Arrays.fill(arr, -1);
		}
		return func_Tabu(dp, obstacleGrid, m, n);
	}

	public static void main(String[] args) {
		Grid_Unique_Paths_II obj = new Grid_Unique_Paths_II();

		int[][] maze = { { 0, 0, 0 }, { 0, 1, 0 }, { 0, 0, 0 } };

		System.out.println("Number of paths with obstacles using Memoization : " + obj.uniquePathsWithObstacles(maze));
		System.out.println(
				"Number of paths with obstacles using tabulation : " + obj.uniquePathsWithObstacles_Tabu(maze));

	}
}
