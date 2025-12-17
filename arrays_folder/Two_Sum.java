package arrays_folder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Two_Sum {

    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;

//-------------------> Brute Force <---------------------------------------------------------------------
//        for (int i = 0; i < n; i++) {
//            for (int j = i + 1; j < n; j++) {
//
//                if (nums[i] + nums[j] == target) return new int[]{i, j};
//            }
//        }

//        ---------------------------------------------

//        HashMap<Integer, Integer> map = new HashMap<>();
//
//        for (int i = 0; i < nums.length; i++) {
//            int ans = target - nums[i];
//            if (map.containsKey(ans)) {
//                return new int[]{map.get(ans), i};
//            }
//            map.put(nums[i], i);
//        }


        //        ---------------------------------------------

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        // sort by value
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int l = 0, r = n - 1;
        while (l < r) {
            int sum = arr[l][0] + arr[r][0];
            if (sum == target) {
                return new int[]{arr[l][1], arr[r][1]};
            } else if (sum < target) {
                l++;
            } else {
                r--;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        Two_Sum obj = new Two_Sum();

        int[] nums = {3, 2, 4};
        int target = 6;
        int[] result = obj.twoSum(nums, target);
        for (int val : result) {
            System.out.println(val + " ");
        }
    }
}
