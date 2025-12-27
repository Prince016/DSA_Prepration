package Strings.Easy;

import java.util.ArrayList;
import java.util.List;

public class LargestOddNumberInString {


    public static List<String> findSubString(String s) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                list.add(s.substring(i, j + 1));
            }
        }
        return list;
    }

    public static String largestOddNumber(String num) {
        int max = 0;
        List<String> res = findSubString(num);
        for (String st : res) {
            int val = Integer.parseInt(st);
            if (val % 2 != 0) {
                max = Math.max(max, val);
            }
        }
        if (max == 0) {
            return "";
        }
        return String.valueOf(max);
    }


    public static String largestOddNumberSimple(String num) {
        int max = 0;
        for (char ch : num.toCharArray()) {
            int val = ch - '0';
            if (val % 2 != 0) {
                max = Math.max(max, val);
            }
        }
        if (max == 0) {
            return "";
        }
        return String.valueOf(max);
    }


//    -------------------< optmizsed >-----------------------------

    public static String largestOddNumberOptimized(String num) {
        for (int i = num.length() - 1; i >= 0; i--) {
            if ((num.charAt(i) - '0') % 2 == 1) {
                return num.substring(0, i + 1);
            }
        }
        return "";
    }

    public static void main(String[] args) {
//        String s = "52";
//        String s = "35427";
        String s = "7542351161";
        System.out.println("result -> " + largestOddNumberOptimized(s));
    }
}
