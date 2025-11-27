package SlidingWindow_TwoPointer;

public class Binary_SubArray_With_Sum {

    public static int numSubarraysWithSum(int[] nums, int goal) {

        return sub_Array_EqualAndLesser(nums, goal) - sub_Array_EqualAndLesser(nums, goal - 1);
    }

    public static int sub_Array_EqualAndLesser(int[] nums, int goal) {
        if (goal < 0) return 0;

        int n = nums.length;
        int l = 0, r = 0, count = 0, sum = 0;
        while (r < n) {
            sum += nums[r];

            while (sum > goal) {
                sum -= nums[l];
                l++;
            }
            count = count + (r - l + 1);

            r++;
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 0, 1, 0, 1};
        int goal = 2;
        System.out.println("Result -> " + numSubarraysWithSum(nums, goal));
    }
}
