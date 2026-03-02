package Recursion.SubSequencesPattern;

import com.sun.tools.jconsole.JConsoleContext;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Subsets_II {


    public void findUniquePossibleCombination(int index, int n, int[] arr, List<Integer> curr, List<List<Integer>> res) {
        res.add(new ArrayList<>(curr));

        for (int i = index; i < n; i++) {
            if (i != index && arr[i] == arr[i - 1]) continue;
            curr.add(arr[i]);
            findUniquePossibleCombination(i + 1, n, arr, curr, res);
            curr.removeLast();
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        findUniquePossibleCombination(0, n, nums, curr, res);
        return res;
    }


    public static void main(String[] args) {

        Subsets_II obj = new Subsets_II();
        int[] arr = {1, 2, 2};

        List<List<Integer>> ans = obj.subsetsWithDup(arr);

        System.out.println("Combinations are: ");
        for (List<Integer> combination : ans) {
            System.out.print("[");
            for (int num : combination) {
                System.out.print(num + " ");
            }
            System.out.println("]");
        }


    }
}
