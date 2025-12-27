package Strings.Easy;

public class ReverseWordsInString {

    public static String reverseSimpleWords(String s) {
        StringBuilder res = new StringBuilder();

        String[] st_arr = s.trim().split(" ");
        for (String st : st_arr) {
            System.out.print(st + ",");
        }
        for (int i = st_arr.length - 1; i >= 0; i--) {
            res.append(st_arr[i]);
            if (i != 0) res.append(" ");
        }
        return res.toString();
    }


    public static String reverseWords(String s) {
        StringBuilder res = new StringBuilder();
        String[] st_arr = s.trim().split("\\s+");
        for (int i = st_arr.length - 1; i >= 0; i--) {
            res.append(st_arr[i]);
            if (i != 0) res.append(" ");
        }
        return res.toString();
    }

    public static void main(String[] args) {
//        String s = "the sky is blue";
        String s = "a good   example";
        System.out.println("Result Simple -> " + reverseSimpleWords(s));
        System.out.println("Result -> " + reverseWords(s));

    }
}
