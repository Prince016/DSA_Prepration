package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Stack;

public class NextGreater {

    public static int[] nextGreater(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n-1; i >= 0; i--) {

            while (!st.isEmpty() && st.peek() <= nums[i]) {
                st.pop();
            }
            if (st.isEmpty()) nge[i] = -1;
            else nge[i] = st.peek();

            st.push(nums[i]);
        }
        return nge;
    }

    public static void main(String[] args) {

        int[] arr = {4, 5, 2, 10};

        System.out.println("Original Array ");
        for (int n : arr) {
            System.out.print(n + " ");
        }

        int[] result = nextGreater(arr);
        System.out.println("\nNext Greater Array");
        for (int n : result) {
            System.out.print(n + " ");
        }
    }
}
