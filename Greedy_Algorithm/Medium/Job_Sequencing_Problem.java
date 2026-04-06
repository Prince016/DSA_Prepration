package Greedy_Algorithm.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Job_Sequencing_Problem {

    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        // code here

        List<int[]> jobs = new ArrayList<>();
        for (int i = 0; i < deadline.length; i++) {
            jobs.add(new int[]{deadline[i], profit[i], i + 1});
        }

        jobs.sort((a, b) -> b[1] - a[1]);

        int maxTime = 0;
        for (int val : deadline) {
            maxTime = Math.max(maxTime, val);
        }

        int[] hash = new int[maxTime + 1];
        Arrays.fill(hash, -1);

        int maxJobs = 0, maxProfit = 0;
        for (int i = 0; i < jobs.size(); i++) {
            int d = jobs.get(i)[0];
            int p = jobs.get(i)[1];
            int id = jobs.get(i)[2];

            for (int j = d; j > 0; j--) {
                if (hash[j] == -1) {
                    maxJobs++;
                    hash[j] = id;
                    maxProfit += p;
                    break;
                }
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        result.add(maxJobs);
        result.add(maxProfit);

        return result;

    }

    public static void main(String[] args) {
        Job_Sequencing_Problem obj = new Job_Sequencing_Problem();

        int[] deadline = {2, 1, 2, 1, 1};
        int[] profit = {100, 19, 27, 25, 15};

        ArrayList<Integer> list = obj.jobSequencing(deadline, profit);

        System.out.println();
        for (int val : list) {
            System.out.print(val + " ");
        }

    }
}
