package DP._2D_3D_DP_on_Grid;

import java.util.Arrays;

public class Grid_Unique_Paths {

	// -----------------> using Memorization <---------------

	public int func(int[][] dp, int i, int j) {
		if (i == 0 && j == 0)
			return 1;
		if (i < 0 || j < 0)
			return 0;
		if (dp[i][j] != -1)
			return dp[i][j];

		int up = func(dp, i - 1, j);
		int left = func(dp, i, j - 1);
		return dp[i][j] = up + left;

	}

	public int uniquePaths(int m, int n) {
		int[][] dp = new int[m][n];
		for (int[] arr : dp) {
			Arrays.fill(arr, -1);
		}
		return func(dp, m - 1, n - 1);
	}

	// -----------------> using Tabulation <---------------

	public int func_Tabu(int[][] dp, int m, int n) {
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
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

	public int uniquePaths_Tabu(int m, int n) {
		int[][] dp = new int[m][n];
		for (int[] arr : dp) {
			Arrays.fill(arr, -1);
		}
		return func_Tabu(dp, m, n);
	}

	public static void main(String[] args) {
		Grid_Unique_Paths obj = new Grid_Unique_Paths();
		int m = 3;
		int n = 2;
		System.out.println("Number of ways using Memoization -> " + obj.uniquePaths(m, n));
		System.out.println("Number of ways using Tabulation ->  " + obj.uniquePaths_Tabu(m, n));

	}
}
