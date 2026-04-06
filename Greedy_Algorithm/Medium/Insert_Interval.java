package Greedy_Algorithm.Medium;

import java.util.ArrayList;
import java.util.List;

public class Insert_Interval {

    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> res = new ArrayList<>();

        int n = intervals.length;
        int newStart = newInterval[0];
        int newEnd = newInterval[1];
        int i = 0;
        while (i < n && intervals[i][1] < newStart) {
            res.add(intervals[i]);
            i++;
        }

        while (i < n && newEnd >= intervals[i][0]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        res.add(newInterval);

        while (i < n) {
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        Insert_Interval obj = new Insert_Interval();
        int[][] intervals = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] newIntervals = {4, 8};

        int[][] result = obj.insert(intervals, newIntervals);

        for (int[] arr : result) {
            for (int val : arr) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}