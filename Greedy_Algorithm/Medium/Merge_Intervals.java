package Greedy_Algorithm.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Merge_Intervals {

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();

        int[] previous = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (previous[1] >= intervals[i][0]) {
                previous[1] = Math.max(previous[1], intervals[i][1]);
            } else {
                res.add(previous);
                previous = intervals[i];
            }
        }
        res.add(previous);
        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        Merge_Intervals obj = new Merge_Intervals();

        int[][] intervals = {{1, 3}, {2, 6}, {7, 8}, {8, 10}, {12, 16}};

        int[][] result = obj.merge(intervals);

        for (int[] arr : result) {
            for (int val : arr) {
                System.out.print(val + " ");
            }
            System.out.println();
        }

    }
}
