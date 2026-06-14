package DP._1D;

import java.util.Arrays;

public class Frog_Jump {

//	-----------------> using Memorization <--------------- 
	public int frogJump(int n, int[] heights, int[] dp) {

		if (n == 0)
			return 0;

		if (n == 1)
			return Math.abs(heights[n] - heights[n - 1]);

		if (dp[n] != -1)
			return dp[n];

		int left = frogJump(n - 1, heights, dp) + Math.abs(heights[n] - heights[n - 1]);
		int right = frogJump(n - 2, heights, dp) + Math.abs(heights[n] - heights[n - 2]);

		return dp[n] = Math.min(left, right);

	}

	public int minCost(int[] height) {
		int n = height.length;
		int[] dp = new int[n + 1];
		Arrays.fill(dp, -1);

		return frogJump(n - 1, height, dp);
	}

	// -----------------> using Tabulation <---------------

	public int minCost_TAB(int[] height) {
		int n = height.length;
		int[] dp = new int[n];

		dp[0] = 0;
		if (n > 1)
			dp[1] = Math.abs(height[1] - height[0]);

		for (int i = 2; i < n; i++) {
			int fs = dp[i - 1] + Math.abs(height[i] - height[i - 1]);
			int ss = dp[i - 2] + Math.abs(height[i] - height[i - 2]);
			dp[i] = Math.min(fs, ss);
		}

		return dp[n - 1];
	}

	// -----------------> using Tabulation With Space <---------------

	public int minCost_TAB_Space(int[] height) {
		int n = height.length;

		if (n == 1)
			return 0;

		int prev2 = 0;
		int prev1 = Math.abs(height[1] - height[0]);

		for (int i = 2; i < n; i++) {
			int fs = prev1 + Math.abs(height[i] - height[i - 1]);
			int ss = prev2 + Math.abs(height[i] - height[i - 2]);
			int curr = Math.min(fs, ss);

			prev2 = prev1;
			prev1 = curr;
		}

		return prev1;
	}

	public static void main(String[] args) {
		Frog_Jump obj = new Frog_Jump();

		int[] height = { 20, 30, 40, 20 };

		System.out.println("Result -> " + obj.minCost(height));
		System.out.println("Result -> " + obj.minCost_TAB(height));
		System.out.println("Result -> " + obj.minCost_TAB_Space(height));
	}
}
