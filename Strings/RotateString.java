package Strings;

import java.util.Arrays;

public class RotateString {


    public static boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;

        String concat = s + s;

        return concat.contains(goal);
    }

    public static void main(String[] args) {

        String s1 = "abcde", s2 = "cdeab";
//        String s1 = "abcde", s2 = "abced";
        System.out.println("Result --> " + rotateString(s1, s2));
    }
}
