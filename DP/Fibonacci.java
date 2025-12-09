package DP;

import java.util.Arrays;

public class Fibonacci {


    //    *******************> Using Memoizaton  <**********************
    public int fib(int n, int[] dp) {
        // If base case return n
        if (n <= 1) return n;

        // If already computed, return stored value
        if (dp[n] != -1) return dp[n];

        // Otherwise compute and store
        dp[n] = fib(n - 1, dp) + fib(n - 2, dp);
        return dp[n];
    }


    //    *******************> Using Tabulation   <**********************

    public int fib2(int n) {
        // If n is 0 return 0
        if (n == 0) return 0;
        // If n is 1 return 1
        if (n == 1) return 1;

        // prev2 stores fib(n-2)
        int prev2 = 0;
        // prev stores fib(n-1)
        int prev = 1;
        // curr stores current fib
        int curr = 0;

        // Loop from 2 to n
        for (int i = 2; i <= n; i++) {
            // Calculate current fib
            curr = prev + prev2;
            // Update prev2
            prev2 = prev;
            // Update prev
            prev = curr;
        }
        // Return final answer
        return prev;
    }

    public static void main(String[] args) {
        int n = 10;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        Fibonacci sol = new Fibonacci();
        System.out.println("Memoizaton -> " + sol.fib(n, dp));
        System.out.println("Tabulation -> " + sol.fib2(n));
    }
}
