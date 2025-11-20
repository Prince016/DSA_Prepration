package Recursion;

import java.util.Stack;

public class SortStackByRecursion {

    public static void insert(Stack<Integer> stack, int top) {
//        sort the stack in decreasing order and for increasing order just reverse the smaller than to greater than
        if (stack.isEmpty() || stack.peek() <= top) {
            stack.push(top);
            return;
        }
        int topVal = stack.pop();
        insert(stack, top);
        stack.push(topVal);
    }

    public static void sortStack(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int top = stack.pop();
            sortStack(stack);
            insert(stack, top);
        }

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

        // Sort the stack
        sortStack(st);

        // Print the reversed stack
        System.out.print("Sorted Stack: ");
        while (!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
        System.out.println();
    }
}
