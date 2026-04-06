package Greedy_Algorithm.Medium;

import java.util.Arrays;

public class Shortest_Job_First {

    public int solve(int bt[]) {
        int n = bt.length;
        int time = 0, waitTime = 0;
        Arrays.sort(bt);
        for (int value : bt) {
            waitTime += time;
            time += value;
        }
        return waitTime / n;
    }

    public static void main(String[] args) {
        Shortest_Job_First obj = new Shortest_Job_First();

        int[] jobs = {4, 3, 7, 1, 2};

        System.out.print("Array Representing Job Durations: ");
        for (int job : jobs) {
            System.out.print(job + " ");
        }
        System.out.println();

        int ans = obj.solve(jobs);

        System.out.println("Average waiting time: " + ans);
    }
}
