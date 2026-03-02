package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.List;

public class Recursion_On_Subsequences {


    public void printSubSequences(int index, List<Integer> curr, List<List<Integer>> res, int[] arr, int n) {
        if (index == n) {
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(arr[index]);
        printSubSequences(index + 1, curr, res, arr, n);
        curr.remove(curr.size() - 1);
        printSubSequences(index + 1, curr, res, arr, n);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int n = nums.length;
        printSubSequences(0, current, res, nums, n);
        return res;
    }

    //=============================================================================================================
    //    ====================> Print subsquencyes whose sum is k  <========================================================
    public void printSubSequences2(int index, List<Integer> curr, List<List<Integer>> res, int[] arr, int n, int sum, int k) {
        if (index == n) {
            if (sum == k)
                res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(arr[index]);
        sum += arr[index];
        printSubSequences2(index + 1, curr, res, arr, n, sum, k);
        curr.remove(curr.size() - 1);
        sum -= arr[index];
        printSubSequences2(index + 1, curr, res, arr, n, sum, k);
    }

    public List<List<Integer>> subsets2(int[] nums, int k) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int n = nums.length;
        int sum = 0;
        printSubSequences2(0, current, res, nums, n, sum, k);

        return res;
    }

    //=============================================================================================================
    //    ====================> Print any one subsquences whose sum is k  <=====================================================

    public boolean printSubSequences3(int index, List<Integer> curr, List<List<Integer>> res, int[] arr, int n, int sum, int k) {
        if (index == n) {
            if (sum == k) {
                res.add(new ArrayList<>(curr));
                return true;
            } else return false;
        }

        curr.add(arr[index]);
        sum += arr[index];
        if (printSubSequences3(index + 1, curr, res, arr, n, sum, k)) {
            return true;
        }

        curr.remove(curr.size() - 1);
        sum -= arr[index];
        if (printSubSequences3(index + 1, curr, res, arr, n, sum, k)) {
            return true;
        }
        return false;
    }

    public List<List<Integer>> subsets3(int[] nums, int k) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int n = nums.length;
        int sum = 0;
        printSubSequences3(0, current, res, nums, n, sum, k);

        return res;
    }

    //=============================================================================================================
    //    ====================> Print the count of subsquences whose sum is k  <=====================================================

    public int printSubSequences4(int index, int[] arr, int n, int sum, int k) {

        if (sum > k) return 0;
        if (index == n) {
            if (sum == k) {
                return 1;
            } else return 0;
        }

        sum += arr[index];
        int l = printSubSequences4(index + 1, arr, n, sum, k);


        sum -= arr[index];
        int r = printSubSequences4(index + 1, arr, n, sum, k);

        return l + r;
    }

    public int subsets4(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        int count = printSubSequences4(0, nums, n, sum, k);

        return count;
    }


    //=============================================================================================================
    //    ====================> Main Method  <=====================================================
    //=============================================================================================================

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


//        ======> Print subsquencyes whose sum is k  <===

        List<List<Integer>> finalResult2 = new ArrayList<>();
        int k = 3;
        finalResult2 = obj.subsets2(nums, k);
        System.out.println("Sub sequences with Sum k ");
        for (List<Integer> val : finalResult2) {
            System.out.println(val);
        }


        //        ======> Print any one subsquences whose sum is k  <===

        List<List<Integer>> finalResult3 = new ArrayList<>();
        int k3 = 3;
        finalResult3 = obj.subsets3(nums, k3);
        System.out.println("Any one Sub sequences with Sum k ");
        for (List<Integer> val : finalResult3) {
            System.out.println(val);
        }

        //        ======> Print the count of  subsquences whose sum is k  <===

        int k4 = 3;
        int finalResult4 = obj.subsets4(nums, k3);
        System.out.println("Count of  Sub sequences with Sum k -> " + finalResult4);


    }
}
