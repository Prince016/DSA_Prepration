package DP._1D;

import java.util.Arrays;

public class Frog_Jump_k {

	public int frogJump(int n, int[] heights, int[] dp, int k) {

		if (n == 0)
			return 0;

		if (dp[n] != -1)
			return dp[n];
		int minStep = Integer.MAX_VALUE;

		for (int i = 1; i <= k; i++) {

			if (n - i >= 0) {

				int jump = frogJump(n - i, heights, dp, k) + Math.abs(heights[n] - heights[n - i]);
				minStep = Math.min(minStep, jump);
			}
		}

		return dp[n] = minStep;

	}

	public int minCost_Memo(int[] height, int k) {
		int n = height.length;
		int[] dp = new int[n + 1];
		Arrays.fill(dp, -1);

		return frogJump(n - 1, height, dp, k);
	}

	// -----------------> using Tabulation <---------------

	public int minCost_TAB(int[] height, int k) {
		int n = height.length;
		int[] dp = new int[n];

		dp[0] = 0;

		for (int i = 1; i < n; i++) {
			int mimSteps = Integer.MAX_VALUE;

			for (int j = 1; j <= k; j++) {
				if (i - j >= 0) {
					int jump = dp[i - j] + Math.abs(height[i] - height[i - j]);
					mimSteps = Math.min(mimSteps, jump);
				}
			}
			dp[i] = mimSteps;
		}

		return dp[n - 1];
	}

	public static void main(String[] args) {
		Frog_Jump_k obj = new Frog_Jump_k();

		int[] height = { 20, 30, 40, 20 };
		int k = 3;

		System.out.println("Result -> " + obj.minCost_Memo(height, k));
		System.out.println("Result -> " + obj.minCost_TAB(height, k));
	}
}
