package Strings.Medium;

import java.util.HashMap;
import java.util.Map;

public class Sum_of_Beauty_of_All_Substrings {


    public int beautySum(String s) {
        int n = s.length();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            Map<Character, Integer> freq = new HashMap<>();
            for (int j = i; j < n; j++) {
                freq.put(s.charAt(j), freq.getOrDefault(s.charAt(j), 0) + 1);

                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;

                for (int val : freq.values()) {
                    min = Math.min(min, val);
                    max = Math.max(max, val);
                }
                sum += (max - min);
            }
        }
        return sum;
    }

    public static void main(String[] args) {

        Sum_of_Beauty_of_All_Substrings obj = new Sum_of_Beauty_of_All_Substrings();

//        String s = "aabcb";
        String s = "aabcbaa";
        System.out.println("Result -> " + obj.beautySum(s));
    }
}
