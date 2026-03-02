package arrays_folder.Easy;

import java.util.HashMap;

public class LongestSubarrayWithK {


    //    ------------< For Positives it is best >----------------
    public static int longestSubarray(int[] nums, int k) {
        int sum = nums[0], l = 0, r = 0, max = 0, n = nums.length;
        int count = 0;

        while (r < n) {

            while (l <= r && sum > k) {
                sum -= nums[l];
                l++;
            }

            if (sum == k) {
                max = Math.max(max, r - l + 1);
                count++;
            }

            r++;
            if (r < n) {
                sum += nums[r];
            }
        }
        return max;
    }

    //    --------------< For the Positives and Negatives >------------------------------------
    public static int longestSubarrayPN(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> preSum = new HashMap<>();
        int sum = 0, max = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            if (sum == k) {
                max = Math.max(max, i + 1);
            }
            int r = sum - k;

            if (preSum.containsKey(r)) {
                int len = i - preSum.get(r);
                max = Math.max(max, len);
            }

            if (!preSum.containsKey(sum)) {
                preSum.put(sum, i);
            }
        }
        return max;
    }


    public static int CountSubarray(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> preSum = new HashMap<>();
        int sum = 0, count = 0;

        preSum.put(0, 1);

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            int r = sum - k;

            count += preSum.getOrDefault(r, 0);

            preSum.put(sum, preSum.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {

//        int[] a = {10, 5, 2, 7, 1, 9};
//        int k = 15;

//        int[] a = {-3, 2, 1};
//        int k = 6;

//        int[] a = {1, 1, 1, 1};
//        int k = 2;

        int[] a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int k = 0;
//        System.out.println("Longest subArray -> " + longestSubarray(a, k));
//        System.out.println("Max Count  -> " + longestSubarrayPN(a, k));
        System.out.println("Max Count  -> " + CountSubarray(a, k));
    }
}
