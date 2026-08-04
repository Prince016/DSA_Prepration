package DP.medium;

import java.util.Arrays;

public class Coin_Change_II {

	// -----------------> using Memorization <---------------

	public int func(int[] arr, int ind, int target, int[][] dp) {
		if (ind == 0) {
			return (target % arr[0] == 0) ? 1 : 0;
		}

		if (dp[ind][target] != -1)
			return dp[ind][target];

		int notTaken = func(arr, ind - 1, target, dp);
		int taken = 0;
		if (arr[ind] <= target) {
			taken = func(arr, ind, target - arr[ind], dp);
		}

		return dp[ind][target] = taken + notTaken;
	}

	public int change(int amount, int[] coins) {
		int n = coins.length;

//        ----------------------------------------------------------------
//    ------->     to understand why we need the target+1 columns <----------
//        dp[index][target]
//        index goes from 0 to n-1 → use n rows.
//                target goes from 0 to amount → use amount + 1 columns.
//
//                A simple way to remember it is:
//
//        If a value can be 0 through X inclusive, you need X + 1 slots to store all those possibilities.
//        ----------------------------------------------------------------------------
		int[][] dp = new int[n][amount + 1];

		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}
		return func(coins, n - 1, amount, dp);
	}

	// -----------------> using Tabulation <---------------
	public int change_Tabu(int amount, int[] coins) {
		int n = coins.length;
		int[][] dp = new int[n][amount + 1];
		return 0;
	}

	public static void main(String[] args) {
		Coin_Change_II obj = new Coin_Change_II();
		int[] arr = { 1, 2, 3 };
		int target = 4;

		System.out.println("result using memoization --> " + obj.change(target, arr));
		System.out.println("result using Tabulation --> " + obj.change_Tabu(target, arr));
	}
}
