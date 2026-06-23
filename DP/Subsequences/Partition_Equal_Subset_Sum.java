package DP.Subsequences;

import java.util.Arrays;

public class Partition_Equal_Subset_Sum {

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

	public boolean canPartition(int[] nums) {
		int n = nums.length;

		int sum = 0;
		for (int val : nums) {
			sum += val;
		}

		if (sum % 2 != 0)
			return false;

		int k = sum / 2;

		int[][] dp = new int[n][k + 1];
		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}

		return func(dp, nums, k, n - 1);
	}

	public static void main(String[] args) {
		Partition_Equal_Subset_Sum obj = new Partition_Equal_Subset_Sum();

	}
}
