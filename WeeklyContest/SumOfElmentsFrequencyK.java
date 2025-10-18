package WeeklyContest;

import java.util.HashMap;
import java.util.Map;

public class SumOfElmentsFrequencyK {

//    Question:->
//        You are given an integer array nums and an integer k.
//        Return an integer denoting the sum of all elements in nums whose frequency is divisible by k, or 0 if there are no such elements.
//        Note: An element is included in the sum exactly as many times as it appears in the array if its total frequency is divisible by©leetcode


    public static int sumDivisibleByK(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        int sum = 0;

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() % k == 0) {
                sum += entry.getKey() * entry.getValue();
            }
        }
        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {3, 4, 5, 1, 2};
        int k = 2;
        System.out.println("Result -> " + sumDivisibleByK(arr, k));


//        Example 1:
//
//        Input: nums = [1,2,2,3,3,3,3,4], k = 2
//
//        Output: 16
//        Explanation:
    //        The number 1 appears once (odd frequency).
    //        The number 2 appears twice (even frequency).
    //        The number 3 appears four times (even frequency).
    //        The number 4 appears once (odd frequency).
//        So, the total sum is 2 + 2 + 3 + 3 + 3 + 3 = 16.
    }
}
