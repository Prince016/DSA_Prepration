package Heaps;

import java.util.*;

public class Task_Scheduler {

    public int leastInterval(char[] tasks, int n) {

        HashMap<Character, Integer> map = new HashMap<>();
        for (char task : tasks) {
            map.put(task, map.getOrDefault(task, 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int val : map.values()) {
            maxHeap.add(val);
        }

        int totalTime = 0;
        while (!maxHeap.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            int cycle = n + 1;
            int i = 0;
            while (!maxHeap.isEmpty() && i < cycle) {
                int freq = maxHeap.poll();
                freq--;
                if (freq > 0) list.add(freq);
                totalTime++;
                i++;
            }
            for (int val : list) {
                maxHeap.add(val);
            }

            if (!maxHeap.isEmpty()) {
                totalTime += cycle - i;
            }
        }
        return totalTime;
    }

    public static void main(String[] args) {
        Task_Scheduler obj = new Task_Scheduler();
        char[] arr = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n = 2;

        System.out.println("Result -> " + obj.leastInterval(arr, n));

    }
}