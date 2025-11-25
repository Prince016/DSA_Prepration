package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Stack;

public class NextGreaterOne {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        int[] nge = new int[10001];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && st.peek() <= nums2[i]) {
                st.pop();
            }
            if (st.isEmpty()) nge[nums2[i]] = -1;
            else nge[nums2[i]] = st.peek();

            st.push(nums2[i]);
        }

        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = nge[nums1[i]];
        }

        return nums1;
    }

    public static void main(String[] args) {

        int[] arr1 = {4, 1, 2};
        int[] arr2 = {1, 3, 4, 2};

        int[] result = nextGreaterElement(arr1, arr2);
        System.out.println("\nNext Greater Array");
        for (int n : result) {
            System.out.print(n + " ");
        }
    }
}
