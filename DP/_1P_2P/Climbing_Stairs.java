package DP._1P_2P;

public class Climbing_Stairs {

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
