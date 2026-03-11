package Stack_And_Queue.Easy;

import java.util.Stack;

public class Queue_implement_By_Stack {

    public static class MyQueue {

        private Stack<Integer> s1;
        private Stack<Integer> s2;

        public MyQueue() {

            s1 = new Stack<>();
            s2 = new Stack<>();
        }

        public void push(int x) {
            s1.push(x);
        }

        public int pop() {
            if (s2.empty()) {
                while (s1.empty() == false) {
                    s2.push(s1.peek());
                    s1.pop();
                }
            }
            int x = s2.peek();
            s2.pop();
            return x;
        }

        public int peek() {
            if (s2.empty()) {
                while (s1.empty() == false) {
                    s2.push(s1.peek());
                    s1.pop();
                }
            }

            return s2.peek();
        }

        public boolean empty() {
            if (s2.size() == 0 && s1.size() == 0) {
                return true;
            }
            return false;
        }
    }


    public static void main(String[] args) {
        MyQueue q = new MyQueue();


        q.push(1);
        q.push(2);
        System.out.println(q.peek());   // 2
        System.out.println(q.pop());   // 2
        System.out.println(q.peek());   // 1
        System.out.println(q.empty()); // false
        System.out.println(q.pop());   // 1
        System.out.println(q.empty()); // true

        // ----- extra tests -----
        q.push(10);
        q.push(20);
        q.push(30);
        while (!q.empty()) {
            System.out.print(q.pop() + " "); // 30 20 10
        }
        System.out.println("\nEmpty? " + q.empty());
    }
}
