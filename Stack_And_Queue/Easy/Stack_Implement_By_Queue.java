package Stack_And_Queue.Easy;

import java.util.LinkedList;
import java.util.Queue;

public class Stack_Implement_By_Queue {

    public static class MyStack {

        private Queue<Integer> q;

        public MyStack() {
            q = new LinkedList<>();
        }

        public void push(int x) {
            q.add(x);
            for (int i = 0; i < q.size() - 1; i++) {
                q.add(q.poll());
            }
        }

        public int pop() {
            return q.poll();
        }

        public int top() {
            return q.peek();
        }

        public boolean empty() {
            return q.isEmpty();
        }
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack();

        // ----- LeetCode example -----
        stack.push(1);
        stack.push(2);
        System.out.println(stack.top());   // 2
        System.out.println(stack.pop());   // 2
        System.out.println(stack.top());   // 1
        System.out.println(stack.empty()); // false
        System.out.println(stack.pop());   // 1
        System.out.println(stack.empty()); // true

        // ----- extra tests -----
        stack.push(10);
        stack.push(20);
        stack.push(30);
        while (!stack.empty()) {
            System.out.print(stack.pop() + " "); // 30 20 10
        }
        System.out.println("\nEmpty? " + stack.empty());
    }
}
