package DP.Subsequences;

import java.util.Arrays;

public class Subset_sum_equal_to_target {

	// -----------------> using Memorization <---------------

	public boolean func(int[][] dp, int[] arr, int k, int ind) {
		if (k == 0)
			return true;
		if (ind == 0)
			return arr[0] == k;

		if (dp[ind][k] != -1) {
			return dp[ind][k] == 1;
		}

		boolean notTaken = func(dp, arr, k, ind - 1);
		boolean taken = false;
		if (k >= arr[ind]) {
			taken = func(dp, arr, k - arr[ind], ind - 1);
		}
		dp[ind][k] = notTaken || taken ? 1 : 0;

		return notTaken || taken;
	}

	public boolean subsetSumToK(int n, int k, int[] arr) {

		int[][] dp = new int[n][k + 1];
		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}

		return func(dp, arr, k, n - 1);
	}

	// -----------------> using Tabulation <---------------

	public boolean subsetSumToK_Tabu(int n, int k, int[] arr) {
		boolean[][] dp = new boolean[n][k + 1];
		for (int i = 0; i < n; i++) {
			dp[i][0] = true;
		}
		if (arr[0] <= k) {
			dp[0][arr[0]] = true;
		}

		for (int ind = 1; ind < n; ind++) {
			for (int target = 1; target <= k; target++) {

				boolean notTaken = dp[ind - 1][target];

				boolean taken = false;
				if (target >= arr[ind]) {
					taken = dp[ind][target - arr[ind]];
				}
				dp[ind][target] = notTaken || taken;
			}
		}

		return dp[n - 1][k];
	}

	public static void main(String[] args) {
		Subset_sum_equal_to_target obj = new Subset_sum_equal_to_target();

		int[] arr = { 1, 2, 3, 4 };
		int k = 4;

		boolean res_memo = obj.subsetSumToK(arr.length, k, arr);
		boolean res_Tabu = obj.subsetSumToK_Tabu(arr.length, k, arr);

		System.out.println("result using memoization --> " + res_memo);
		System.out.println("result using Tabulation --> " + res_Tabu);

	}
}
