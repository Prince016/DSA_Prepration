package Strings.Easy;

public class RemoveOutermostParentheses {

    public static String removeOuterParentheses(String s) {

        StringBuilder result = new StringBuilder();
        int i = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (i > 0) result.append(ch);
                i++;
            } else if (ch == ')') {
                i--;
                if (i > 0) result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {

        String s = "(()())(())";
        System.out.println("Result -> " + removeOuterParentheses(s));
    }
}
