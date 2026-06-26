package DP.Stocks;

import java.util.Arrays;

public class Buy_Sell_Stock_II {
//	Easy way to remember
//	Memoization = Top-Down = Recursion + DP array
//	Tabulation = Bottom-Up = Loops + DP table

	// -----------------> using Memorization <---------------
	public int func(int ind, int buy, int[][] dp, int[] arr) {
		if (ind == arr.length) {
			return 0;
		}

		if (dp[ind][buy] != -1)
			return dp[ind][buy];

		int profit = 0;
		if (buy == 1) {
			profit = Math.max((-arr[ind] + func(ind + 1, 0, dp, arr)), (0 + func(ind + 1, 1, dp, arr)));
		} else {
			profit = Math.max((arr[ind] + func(ind + 1, 1, dp, arr)), (0 + func(ind + 1, 0, dp, arr)));

		}
		return dp[ind][buy] = profit;
	}

	public int maxProfit(int[] prices) {
		int n = prices.length;
		if (n == 0)
			return 0;
		int[][] dp = new int[n][2];

		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}

		return func(0, 1, dp, prices);
	}

	// -----------------> using Tabulation <---------------
	public int maxProfit_Tabu(int[] prices) {
		int n = prices.length;
		int[][] dp = new int[n + 1][2];

		dp[n][0] = dp[n][1] = 0;

		for (int ind = n - 1; ind >= 0; ind--) {
			for (int buy = 0; buy < 2; buy++) {
				int profit = 0;
				if (buy == 1) {
					profit = Math.max((-prices[ind] + dp[ind + 1][0]), (0 + dp[ind + 1][1]));
				} else {
					profit = Math.max((prices[ind] + dp[ind + 1][1]), (0 + dp[ind + 1][0]));
				}
				dp[ind][buy] = profit;
			}
		}

		return dp[0][1];
	}

	// -----------------> using Tabulation with space <---------------
//	public int maxProfit_Tabu_Space(int[] prices) {
//		int n = prices.length;
//
//		int[][] dp = new int[n][2];
//
//		return;
//	}

	public static void main(String[] args) {

		Buy_Sell_Stock_II obj = new Buy_Sell_Stock_II();

		int arr[] = { 7, 1, 5, 3, 6, 4 };

		System.out.println("Result using Memo --> " + obj.maxProfit(arr));
		System.out.println("Result using Tabu --> " + obj.maxProfit_Tabu(arr));
//		System.out.println("Result using Tabu with space --> " + obj.maxProfit_Tabu_Space(arr));
	}

}
