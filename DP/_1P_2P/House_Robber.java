package DP._1P_2P;

public class House_Robber {

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
        }
        return dp[nums.length - 1];
    }

    public static void main(String[] args) {


    }

    public static class Climbing_Stairs {

        public int climbStairs(int n) {

            if (n == 0 || n == 1) {
                return 1;
            }
            int prev = 1, curr = 1;

            for (int i = 2; i <= n; i++) {
                int temp = curr;
                curr = prev + curr;
                prev = temp;
            }
            return curr;

        }

        public static void main(String[] args) {

            Climbing_Stairs obj = new Climbing_Stairs();
        }
    }
}
