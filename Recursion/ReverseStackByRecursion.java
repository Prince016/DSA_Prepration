package Recursion;

import java.util.Stack;

public class ReverseStackByRecursion {

    public static void insertAtBottom(Stack<Integer> st, int top) {
        if (st.isEmpty()) {
            st.push(top);
            return;
        }

        int topVal = st.pop();

        insertAtBottom(st, top);

        st.push(topVal);
    }

    public static void reverseStack(Stack<Integer> st) {

        if (st.isEmpty()) return;

        int top = st.pop();

        reverseStack(st);

        insertAtBottom(st, top);

    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(1);
        st.push(3);
        st.push(2);

        // Print the  stack
        System.out.print("Original Stack: ");
        while (!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
        System.out.println();

        st.push(4);
        st.push(1);
        st.push(3);
        st.push(2);

        // Reverse the stack
        ReverseStackByRecursion.reverseStack(st);

        // Print the reversed stack
        System.out.print("Reversed Stack: ");
        while (!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
        System.out.println();
    }
}
