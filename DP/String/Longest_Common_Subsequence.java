package DP.String;

import java.util.Arrays;

public class Longest_Common_Subsequence {

	// -----------------> using Memorization <---------------
	public int func(int i, int j, String s1, String s2, int[][] dp) {
		if (i < 0 || j < 0)
			return 0;

		if (dp[i][j] != -1)
			return dp[i][j];

		if (s1.charAt(i) == s2.charAt(j))
			return 1 + func(i - 1, j - 1, s1, s2, dp);

		return dp[i][j] = Math.max(func(i - 1, j, s1, s2, dp), func(i, j - 1, s1, s2, dp));
	}

	public int longestCommonSubsequence(String text1, String text2) {
		int m = text1.length();
		int n = text2.length();
		int[][] dp = new int[m][n];
		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}
		return func(m - 1, n - 1, text1, text2, dp);

	}

	// -----------------> using Tabulation <---------------
	public int longestCommonSubsequence_Tabu(String s1, String s2) {
		int m = s1.length();
		int n = s2.length();
		int[][] dp = new int[m + 1][n + 1];

		for (int i = 1; i <= m; i++) {
			for (int j = 1; j <= n; j++) {
				if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
					dp[i][j] = 1 + dp[i - 1][j - 1];
				} else {
					dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
				}
			}
		}

		return dp[m][n];
	}

	public static void main(String[] args) {
		Longest_Common_Subsequence obj = new Longest_Common_Subsequence();
		String s1 = "abcde";
		String s2 = "ace";

		System.out.println("LCS: using memo " + obj.longestCommonSubsequence(s1, s2));
		System.out.println("LCS: using Tabu " + obj.longestCommonSubsequence_Tabu(s1, s2));
	}
}
