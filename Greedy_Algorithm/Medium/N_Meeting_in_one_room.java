package Greedy_Algorithm.Medium;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class N_Meeting_in_one_room {


    public List<Integer> maxMeetings1(int[] start, int[] end) {
        List<int[]> meetings = new ArrayList<>();
        for (int i = 0; i < start.length; i++) {
            meetings.add(new int[]{end[i], start[i], i + 1});

        }

        meetings.sort(Comparator.comparingInt(a -> a[0]));

        List<Integer> result = new ArrayList<>();
        int lastEnd = -1;

        for (int[] m : meetings) {
            if (m[1] > lastEnd) {
                result.add(m[2]);
                lastEnd = m[0];
            }
        }

        return result;
    }

    //    ---------------> by me <-----------
    public int maxMeetings(int start[], int end[]) {
        List<int[]> meetings = new ArrayList<>();
        for (int i = 0; i < start.length; i++) {
            meetings.add(new int[]{end[i], start[i], i + 1});
        }

        meetings.sort(Comparator.comparingInt(a -> a[0]));

        List<Integer> res = new ArrayList<>();
        int lastEnd = meetings.get(0)[0];
        for (int[] meet : meetings) {
            if (meet[1] > lastEnd) {
                res.add(meet[2]);
                lastEnd = meet[0];
            }
        }
        return res.size() + 1;
    }


    public static void main(String[] args) {
        N_Meeting_in_one_room obj = new N_Meeting_in_one_room();

        int[] start = {1, 3, 0, 5, 8, 5};
        int[] end = {2, 4, 6, 7, 9, 9};

        List<Integer> res = obj.maxMeetings1(start, end);

        for (int idx : res) {
            System.out.print(idx + " ");
        }

        System.out.println("\n" + "Result --> " + obj.maxMeetings(start, end));

    }
}
