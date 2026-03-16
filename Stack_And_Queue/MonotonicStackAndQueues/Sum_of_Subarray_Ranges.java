package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Stack;

public class Sum_of_Subarray_Ranges {


    //========================> brute Force  <====================================
    public long subArrayRanges1(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            int max = nums[i], min = nums[i];
            for (int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                sum = sum + (max - min);
            }
        }

        return sum;
    }


    //========================>  Optimal Solution <====================================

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

    public int[] NGR(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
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

    public int[] NGl(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }

            ans[i] = !st.isEmpty() ? st.peek() : -1;

            st.push(i);
        }
        return ans;

    }

    public long sumSubarrayMins(int[] arr) {

        int n = arr.length;
        long sum = 0;

        int[] nsr = NSR(arr);
        int[] nsl = NSl(arr);

        for (int i = 0; i < n; i++) {
            int left = i - nsl[i];
            int right = nsr[i] - i;
            long totalSubArr = (left * right) * 1L;
            long val = (totalSubArr * arr[i]);

            sum = ((sum + val));
        }

        return sum;
    }

    public long sumSubarrayMaxs(int[] arr) {

        int n = arr.length;
        long sum = 0;

        int[] nsr = NGR(arr);
        int[] nsl = NGl(arr);

        for (int i = 0; i < n; i++) {
            int left = i - nsl[i];
            int right = nsr[i] - i;
            long totalSubArr = (left * right) * 1L;
            long val = (totalSubArr * arr[i]);

            sum = ((sum + val));
        }

        return sum;
    }


    public long subArrayRanges(int[] nums) {

        return sumSubarrayMaxs(nums) - sumSubarrayMins(nums);
    }


    public static void main(String[] args) {
        Sum_of_Subarray_Ranges obj = new Sum_of_Subarray_Ranges();

        int[] arr = {1, 2, 3};
        System.out.println("Result burte force -> " + obj.subArrayRanges1(arr));
        System.out.println("Result -> " + obj.subArrayRanges(arr));
    }
}
