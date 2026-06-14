package DP._2D_3D_DP_on_Grid;

import java.util.Arrays;

public class Ninjas_Training {

//	-----------------> using Memorization <--------------- 

	public int traing(int day, int last, int[][] points, int[][] dp) {

		if (dp[day][last] != -1) {
			return dp[day][last];
		}

		if (day == 0) {
			int max = 0;
			for (int i = 0; i < 3; i++) {
				if (i != last) {
					max = Math.max(max, points[0][i]);
				}
			}
			return dp[day][last] = max;
		}

		int max = 0;

		for (int i = 0; i < 3; i++) {
			if (i != last) {
				int activity = traing(day - 1, last, points, dp) + points[day][i];
				max = Math.max(max, activity);
			}
		}

		return dp[day][last] = max;

	}

	public int ninjaTraining_Memo(int n, int[][] points) {
		int[][] dp = new int[n][4];

		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}
		return traing(n - 1, 3, points, dp);
	}

	// -----------------> using Tabulation <---------------

	public int ninjaTraining_Tab(int n, int[][] points) {

	}

	// -----------------> using Tabulation With Space <---------------

	public int ninjaTraining_Tab_Space(int n, int[][] points) {

	}

	public static void main(String[] args) {
		Ninjas_Training obj = new Ninjas_Training();

		int[][] points = { { 10, 40, 70 }, { 20, 50, 80 }, { 30, 60, 90 } };
		int n = points.length;
		System.out.println("Memoization -> " + obj.ninjaTraining_Memo(n, points));
		System.out.println("tabulation -> " + obj.ninjaTraining_Tab(n, points));
		System.out.println("Tabulation with Space -> " + obj.ninjaTraining_Tab_Space(n, points));
	}
}
