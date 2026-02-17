package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.List;

public class Recursion_On_Subsequences {


    public void printSubSequences(int index, List<Integer> curr, List<List<Integer>> res, int[] arr, int n) {

        if (index == n) {
            res.add(new ArrayList<>(curr));
            return;
        }


        printSubSequences(index + 1, curr, res, arr, n);

        curr.add(arr[index]);

        printSubSequences(index + 1, curr, res, arr, n);

        curr.remove(curr.size() - 1);

    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int n = nums.length;
        printSubSequences(0, current, res, nums, n);

        return res;
    }


    public static void main(String[] args) {
        Recursion_On_Subsequences obj = new Recursion_On_Subsequences();

//        *********************************************************************
        //        Time Complexity =>  O( (2 rasied to power n) * n)
        //        Space Complexity => O(n)
//        *********************************************************************
        int[] nums = {1, 2, 3};
        List<List<Integer>> finalResult = new ArrayList<>();
        finalResult = obj.subsets(nums);

        for (List<Integer> val : finalResult) {
            System.out.println(val);
        }
    }
}
