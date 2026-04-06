package Greedy_Algorithm.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Non_overlapping_Intervals {

    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int n = intervals.length;
        int count = 0;
        int lastEnd = intervals[0][1];
        for (int i = 1; i < n; i++) {
            if (lastEnd <= intervals[i][0]) {
                lastEnd = intervals[i][1];
            } else {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Non_overlapping_Intervals obj = new Non_overlapping_Intervals();

        int[][] intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};

        int result = obj.eraseOverlapIntervals(intervals);

        System.out.println("Result --> " + result);
    }
}
