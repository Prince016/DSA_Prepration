package arrays_folder.Medium;

import java.util.HashMap;
import java.util.Map;

public class Majority_Element {


    //    -----------------------------------------------------------------------------
    //    -----------> Will be doing With  Moore's Voting Algorithm <-------------
    //    -----------------------------------------------------------------------------


    //    --------- < My Solution  >----------------------
    public int majorityElement1(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int max[] = {1, nums[0]};
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
                int val = map.get(nums[i]);
                int result = Math.max(max[0], val);

                if (max[0] < val) {
                    max[0] = result;
                    max[1] = nums[i];
                }
//                if (max[0] > n / 2) {
//                    return max[1];
//                }
            } else {
                map.put(nums[i], 1);
            }
        }
//        return -1;
        return max[0];
    }

    //    ------------ < Better solution  > ---------------------------------

    public int majorityElement2(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > n / 2) {
                return entry.getKey();
            }
        }

        return -1;
    }

    //    ------------ < optimal solution by the MVA (Moore's Voting Algorithm)  > ---------------------------------
    public int majorityElement(int[] nums) {

        int count = 0, element = nums[0];
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (count == 0) {
                count = 1;
                element = nums[i];
            } else if (nums[i] == element) {
                count++;
            } else count--;
        }

        int count1=0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == element) count1++;
        }
        if (count1 > n / 2) return element;

        return -1;
    }

//    -------------------------> My way <---------------------------------
    public int majorityElement3(int[] nums) {
        int count = 0;
        int ele = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                ele = nums[i];
            }
            count = nums[i] == ele ? count + 1 : count - 1;
        }

        return ele;
    }


    public static void main(String[] args) {

        Majority_Element obj = new Majority_Element();

        int num[] = {6, 5, 5};
//        int num[] = {1};
        System.out.println("Result -> " + obj.majorityElement2(num));

    }
}
