package SlidingWindow_TwoPointer;

public class Max_Consecutives_Ones_III {

    public static int longestOnes(int[] nums, int k) {

        int l = 0, r = 0, zero = 0, maxlen = 0;

        while (r < nums.length) {

            if (nums[r] == 0) zero++;

            if (zero > k) {
                if (nums[l] == 0) zero--;
                l++;
            }
            if (zero <= k) {
                int len = r - l + 1;
                maxlen = Math.max(maxlen, len);
            }
            r++;
        }

        return maxlen;
    }

    public int longestOnes2(int[] nums, int k) {
        int n = nums.length;
        int l = 0, r = 0, max = 0, zero = 0;

        while (r < n) {
            if (nums[r] == 0) {
                zero++;
            }
            while (zero > k) {
                if (nums[l] == 0)
                    zero--;
                l++;
            }
            max = Math.max(max, r - l + 1);
            r++;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k = 2;
        System.out.println("Result -> " + longestOnes(nums, k));
    }
}
