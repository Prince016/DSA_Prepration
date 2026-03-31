package Heaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Sort_K_sorted_array {

    public List<Integer> sortNearlySortedArray(List<Integer> arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        List<Integer> result = new ArrayList<>();

        for (int num : arr) {
            if (minHeap.size() <= k) {
                minHeap.add(num);
            } else {
                result.add(minHeap.poll());
                minHeap.add(num);
            }
        }
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll());
        }
        return result;
    }

    public static void main(String[] args) {
        Sort_K_sorted_array obj = new Sort_K_sorted_array();
        List<Integer> arr = Arrays.asList(6, 5, 3, 2, 8, 10, 9);
        int k = 3;

        System.out.println("Original Array ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        List<Integer> sortedArr = obj.sortNearlySortedArray(arr, k);

        System.out.println("\n After sorted Array ");
        for (int num : sortedArr) {
            System.out.print(num + " ");
        }
    }
}
