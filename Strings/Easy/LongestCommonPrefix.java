package Strings.Easy;

import java.util.Arrays;

public class LongestCommonPrefix {


    public static String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder();
        Arrays.sort(strs);
        String first = strs[0], last = strs[strs.length - 1];
        int min = Math.min(first.length(), last.length());

        for (int i = 0; i < min; i++) {
            if (first.charAt(i) != last.charAt(i)) {
                return res.toString();
            }
            res.append(first.charAt(i));
        }
        return res.toString();
    }

    public static void main(String[] args) {
        String[] str_arr = {"flower", "flow", "flight"};
        System.out.println("Result -> " + longestCommonPrefix(str_arr));
    }
}
