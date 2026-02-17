package arrays_folder.Medium;

import java.util.HashSet;

public class Longest_Consecutive_Sequence {


    public int longestConsecutive(int[] nums) {

        int n = nums.length;
        if (n == 0) return 0;

        int longest = 1;

        HashSet<Integer> set = new HashSet<>();

        for (int el : nums) {
            set.add(el);
        }

        for (int val : set) {
            if (!set.contains(val - 1)) {
                int count = 1;
                int x = val;
                while (set.contains(x + 1)) {
                    x++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }


    public static void main(String[] args) {
        Longest_Consecutive_Sequence obj = new Longest_Consecutive_Sequence();

        int[] arr = {100, 4, 200, 1, 3, 2};

        System.out.println("Result -> " + obj.longestConsecutive(arr));
    }
}
