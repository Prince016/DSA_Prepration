package arrays_folder.Easy;

import java.util.HashMap;
import java.util.Map;

public class SingleNumber {

    public static int singleNumber(int[] nums) {

        int n = nums.length;
        HashMap<Integer, Integer> hmap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if (hmap.containsKey(nums[i])) {
                hmap.put(nums[i], hmap.get(nums[i]) + 1);
            } else {
                hmap.put(nums[i], 1);
            }
        }

        for (Map.Entry<Integer, Integer> it : hmap.entrySet()) {
            if (it.getValue() == 1) {
                return it.getKey();
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {2, 2, 1, 1, 3};
        System.out.println("Result -> " + singleNumber(arr));
    }

}
