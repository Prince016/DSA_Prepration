package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.List;

public class Combination_Sum_III {

    public void findCombinationSum3(int last, int size, int target, List<Integer> curr, List<List<Integer>> res) {

        if (target == 0 && curr.size() == size) {
            res.add(new ArrayList<>(curr));
            return;
        }

        if (target <= 0 || curr.size() > size) return;

        for (int i = last; i <= 9; i++) {
            if (i <= target) {
                curr.add(i);
                findCombinationSum3(i + 1, size, target - i, curr, res);
                curr.removeLast();
            } else {
                break;
            }
        }


    }

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        findCombinationSum3(1, k, n, curr, res);
        return res;
    }

    public static void main(String[] args) {

        Combination_Sum_III obj = new Combination_Sum_III();

        int k = 3, n = 7;
        List<List<Integer>> ans = obj.combinationSum3(k, n);

        System.out.println("Combinations are: ");
        for (List<Integer> combination : ans) {
            for (int num : combination) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

    }
}
