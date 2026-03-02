package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Subsets_I {

    public void findSubsetsSum(int index, int n, int[] arr, int sum, List<Integer> res) {
        if (index == n) {
            res.add(sum);
            return;
        }
        findSubsetsSum(index + 1, n, arr, sum + arr[index], res);
        findSubsetsSum(index + 1, n, arr, sum, res);
    }

    public List<Integer> subsetSums(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int sum = 0;
        int n = nums.length;
        findSubsetsSum(0, n, nums, sum, res);
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        Subsets_I obj = new Subsets_I();

//        int arr[] = {5, 2, 1};
        int arr[] = {2, 3};

        List<Integer> result = obj.subsetSums(arr);
        for (int val : result) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
