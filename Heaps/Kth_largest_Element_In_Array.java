package Heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class Kth_largest_Element_In_Array {

    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int num : nums) {
            if (heap.size() < k) {
                heap.add(num);
            } else {
                if (num > heap.peek()) {
                    heap.poll();
                    heap.add(num);
                }
            }
        }
        return heap.peek();
    }

    public int findKthSmallest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            if (heap.size() < k) {
                heap.add(num);
            } else {
                if (num < heap.peek()) {
                    heap.poll();
                    heap.add(num);
                }
            }
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        Kth_largest_Element_In_Array obj = new Kth_largest_Element_In_Array();

        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;
        System.out.println("Result" + k + " largest -> " + obj.findKthLargest(arr, k));
        System.out.println("REsult " + k + " Smallest -> " + obj.findKthSmallest(arr, k));
    }
}
