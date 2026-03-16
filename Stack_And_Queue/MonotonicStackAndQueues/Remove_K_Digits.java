package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Stack;

public class Remove_K_Digits {

    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {
            char ch = num.charAt(i);
            while (!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }

            st.push(ch);
        }
        while (k > 0) {
            st.pop();
            k--;
        }
        if (st.isEmpty()) return "0";

        StringBuilder res = new StringBuilder();

        while (!st.isEmpty()) {
            res.append(st.pop());
        }

        while (res.length() > 0 && res.charAt(res.length() - 1) == '0') {
            res.deleteCharAt(res.length() - 1);
        }
        res.reverse();
        if (res.isEmpty()) return "0";


        return res.toString();
    }

    public static void main(String[] args) {

        Remove_K_Digits obj = new Remove_K_Digits();

        String num = "1432219";
        int k = 3;
        System.out.println("Result => " + obj.removeKdigits(num, k));
    }
}
