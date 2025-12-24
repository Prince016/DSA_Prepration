package arrays_folder.Medium;

public class Maximum_SubArray {


    //    -----------------------------------------------------------------------------
    //    -----------> Will be doing With  Kadane's Algorithm <-------------
    //    -----------------------------------------------------------------------------


    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int n = nums.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];

            if (sum > max) {
                max = sum;
            }
            if (sum < 0) sum = 0;
        }
        return max;
    }

    //    ---------------------------------------------------
//    Basically we also keep track of the sub array which give the max sum
    public int[] maxSubArray_With_SubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int n = nums.length;
        int sum = 0;
        int start = -1, end = -1, ansStart = -1;
        for (int i = 0; i < n; i++) {
            if (sum == 0) start = i;
            sum += nums[i];

            if (sum > max) {
                max = sum;
                ansStart = start;
                end = i;

            }
            if (sum < 0) sum = 0;
        }

        int[] result = new int[end - ansStart + 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = nums[ansStart];
            ansStart++;
        }


        return result;
    }

    public static void main(String[] args) {
        Maximum_SubArray obj = new Maximum_SubArray();

        int nums[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum Sum of the Array  -> " + obj.maxSubArray(nums));

        int ans[] = obj.maxSubArray_With_SubArray(nums);

        for (int n : ans) {
            System.out.print(n + ", ");
        }

    }
}
