package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Combination_Sum_II {


    public void findCombinaton(int index, int target, int[] arr, List<Integer> curr, List<List<Integer>> res) {

        if (target < 0) return;

        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = index; i < arr.length; i++) {

            if (i > index && arr[i] == arr[i - 1]) continue;

            if (arr[i] > target) {
                break;
            }

            curr.add(arr[i]);
            findCombinaton(i + 1, target - arr[i], arr, curr, res);
            curr.removeLast();
        }

    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        findCombinaton(0, target, candidates, curr, res);
        return res;
    }

    public static void main(String[] args) {
        Combination_Sum_II obj = new Combination_Sum_II();

        int[] v = {10, 1, 2, 7, 6, 1, 5};
        int target = 8;

        List<List<Integer>> ans = obj.combinationSum2(v, target);

        System.out.println("Combinations are: ");
        for (List<Integer> combination : ans) {
            for (int num : combination) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

    }
}
