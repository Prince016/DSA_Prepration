package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Stack;

public class Sum_of_Subarray_Minimums {

    //========================> brute Force  <====================================
    public int sumSubarrayMins1(int[] arr) {
        int n = arr.length;
        int mod = (int) 1e9 + 7;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            int mini = arr[i];
            for (int j = i; j < n; j++) {
                mini = Math.min(mini, arr[j]);
                sum = (sum + mini) % mod;
            }
        }
        return sum;
    }


    //========================> Optimal Solution <====================================

    public int[] NSR(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            ans[i] = !st.isEmpty() ? st.peek() : n;

            st.push(i);
        }
        return ans;
    }

    public int[] NSl(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            ans[i] = !st.isEmpty() ? st.peek() : -1;

            st.push(i);
        }
        return ans;

    }

    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        int sum = 0;
        int mod = (int) 1e9 + 7;

        int[] nsr = NSR(arr);
        int[] nsl = NSl(arr);

        for (int i = 0; i < n; i++) {
            int left = i - nsl[i];
            int right = nsr[i] - i;
            long totalSubArr = (left * right) * 1L;
            long val = (totalSubArr * arr[i]) % mod;

            sum = (int) ((sum + val) % mod);
        }

        return sum;
    }


    public static void main(String[] args) {
        Sum_of_Subarray_Minimums obj = new Sum_of_Subarray_Minimums();

        int[] arr = {3, 1, 2, 4};
        System.out.println("Result --> " + obj.sumSubarrayMins(arr));
    }
}
