package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Stack;

public class NextGreaterII {

    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = (2 * n - 1); i >= 0; i--) {

            while (!st.isEmpty() && st.peek() <= nums[i % n]) {
                st.pop();
            }

            nge[i % n] = st.isEmpty() ? -1 : st.peek();
            st.push(nums[i % n]);
        }
        return nge;
    }

    public static void main(String[] args) {


        int[] arr = {1, 2, 3, 4, 3};

        System.out.println("Original Array ");
        for (int n : arr) {
            System.out.print(n + " ");
        }

        int[] result = nextGreaterElements(arr);
        System.out.println("\nNext Greater Array");
        for (int n : result) {
            System.out.print(n + " ");
        }
    }
}
