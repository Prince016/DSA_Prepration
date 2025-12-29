package Strings.Medium;

public class String_to_Integer_atoi {

    public int myAtoi(String s) {
        long res = 0;
        int sign = 1, i = 0;

//        ignore the whitespace
        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        if (i == s.length()) return 0;

        if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if (s.charAt(i) == '+') {
            i++;
        }

        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;

        while (i < s.length()) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') break;

            res = res * 10 + (ch - '0');

            if ((sign * res) >= max) return max;
            if ((sign * res) <= min) return min;

            i++;
        }

        return (int) (sign * res);
    }


    public static void main(String[] args) {
        String_to_Integer_atoi obj = new String_to_Integer_atoi();

        String s = " -042";
        System.out.println("Result -> " + obj.myAtoi(s));
    }
}
