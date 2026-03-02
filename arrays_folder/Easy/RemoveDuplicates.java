package arrays_folder.Easy;

import java.util.HashSet;

public class RemoveDuplicates {

    public static int removeDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int k = set.size();
        int j = 0;
        for (int x : set) {
            nums[j++] = x;
        }
        return k;

    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2};

        System.out.println(" final output -> " + removeDuplicates(arr));
    }
}
