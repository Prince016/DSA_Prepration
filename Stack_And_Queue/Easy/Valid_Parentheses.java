package Stack_And_Queue.Easy;

import java.util.Stack;

public class Valid_Parentheses {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (Character it : s.toCharArray()) {
            if (it == '(' || it == '[' || it == '{') stack.push(it);
            else {
                if (stack.isEmpty()) return false;
                char ch = stack.pop();
                if ((it == ')' && ch == '(') || (it == ']' && ch == '[') || (it == '}' && ch == '{')) continue;
                else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String s = "()[]{}";
        System.out.println("Result -> " + isValid(s));
    }
}
