package Stack_And_Queue.Easy;

import java.util.Stack;

public class BasicCalculatortwo {


    public static int calculate(String s) {

        Stack<Integer> stack = new Stack<>();
        int n = s.length();
        char sign = '+';

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int val = 0;
                while (i < n && Character.isDigit(s.charAt(i))) {
                    val = val * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i--;
                if (sign == '+') stack.push(val);
                else if (sign == '-') stack.push(-val);
                else if (sign == '*') {
                    int a = stack.pop();
                    int ans = a * val;
                    stack.push(ans);
                } else if (sign == '/') {
                    int a = stack.pop();
                    int ans = a / val;
                    stack.push(ans);
                }
            } else if (ch != ' ') {
                sign = ch;
            }
        }

        int sum = 0;
        while (!stack.isEmpty()) {
            sum += stack.pop();
        }

        return sum;
    }

    public static void main(String[] args) {
        String s = "42";
        System.out.println("Result -> " + calculate(s));
    }
}
