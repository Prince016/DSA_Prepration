package DP.LIS;

import java.util.Arrays;

public class Longest_Increasing_Subsequence {

	// -----------------> using Memorization <---------------
	public int func(int ind, int prev, int n, int[][] dp, int[] nums) {
		if (ind == n) {
			return 0;
		}

		if (dp[ind][prev + 1] != -1)
			return dp[ind][prev + 1];

//	   don't take it current element
		int len = 0 + func(ind + 1, prev, n, dp, nums);

		if (prev == -1 || nums[ind] > nums[prev]) {
			len = Math.max(len, 1 + func(ind + 1, ind, n, dp, nums));
		}

		return dp[ind][prev + 1] = len;
	}

	public int LIS(int[] nums) {
		int n = nums.length;
		int[][] dp = new int[n][n + 1];
		for (int row[] : dp) {
			Arrays.fill(row, -1);
		}
		return func(0, -1, n, dp, nums);
	}

	// -----------------> using Tabuation <---------------

	public int LIS_Tabu(int[] nums) {
		int n = nums.length;
		int[][] dp = new int[n + 1][n + 1];

		for (int prev = 0; prev <= n; prev++) {
			dp[n][prev] = 0;
		}

		for (int ind = n - 1; ind >= 0; ind--) {
			for (int prev = ind - 1; prev >= -1; prev--) {

				int notTake = dp[ind + 1][prev + 1];
				int take = 0;

				if (prev == -1 || nums[ind] > nums[prev]) {
					take = 1 + dp[ind + 1][ind + 1];
				}
				dp[ind][prev + 1] = Math.max(take, notTake);
			}
		}
		return dp[0][0];
	}

	public static void main(String[] args) {
		Longest_Increasing_Subsequence obj = new Longest_Increasing_Subsequence();

		int[] nums = { 10, 9, 2, 5, 3, 7, 101, 18 };

		System.out.println("Result --> " + obj.LIS(nums));
		System.out.println("Result  using tabu--> " + obj.LIS_Tabu(nums));

	}
}
