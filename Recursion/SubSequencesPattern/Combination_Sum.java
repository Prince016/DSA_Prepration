package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.List;

public class Combination_Sum {


    public void findCombinationSumb(int index, int target, int[] arr, List<Integer> curr, List<List<Integer>> res) {

        if (index == arr.length) {
            if (target == 0) {
                res.add(new ArrayList<>(curr));
            }
            return;
        }

        if (arr[index] <= target) {
            curr.add(arr[index]);
            findCombinationSumb(index, target - arr[index], arr, curr, res);
            curr.removeLast();
        }
        findCombinationSumb(index + 1, target, arr, curr, res);
    }

    //====================> Easy to Read  <===================================
    public void findCombinationSumb2(int index, int target, int[] arr, List<Integer> curr, List<List<Integer>> res) {


        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }
        if (target < 0) return;
        if (index >= arr.length) return;


        curr.add(arr[index]);
        findCombinationSumb2(index, target - arr[index], arr, curr, res);
        curr.removeLast();
        findCombinationSumb2(index + 1, target, arr, curr, res);
    }


    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        findCombinationSumb2(0, target, candidates, curr, res);
        return res;
    }

    public static void main(String[] args) {
        Combination_Sum obj = new Combination_Sum();

        int[] v = {2, 3, 6, 7};
        int target = 7;

        List<List<Integer>> ans = obj.combinationSum(v, target);

        System.out.println("Combinations are: ");
        for (List<Integer> combination : ans) {
            for (int num : combination) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
