package Greedy_Algorithm.Easy;

public class Valid_Parenthesis_String {

    public boolean checkValidString(String s) {

        int min = 0, max = 0;

        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                min++;
                max++;
            } else if (ch == ')') {
                min--;
                max--;
            } else {
                min--;
                max++;
            }
            if (max < 0) return false;
            if (min < 0) min = 0;
        }

        return min == 0;
    }


    public static void main(String[] args) {
        Valid_Parenthesis_String obj = new Valid_Parenthesis_String();

        String s1 = "(((((()*)(*)*))())())(()())())))((**)))))(()())()";

        if (obj.checkValidString(s1)) {
            System.out.println("Valid parenthesis string");
        } else {
            System.out.println("Invalid parenthesis string");
        }
    }
}
