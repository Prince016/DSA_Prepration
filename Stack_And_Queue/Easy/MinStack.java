package Stack_And_Queue.Easy;

import java.util.Stack;

public class MinStack {

    class Pair {
        int x, y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = x;
        }
    }

    Stack<Pair> st;

//    public MinStack() {
//        st = new Stack<>();
//    }

//    public void push(int val) {
//        int min;
//        if (st.isEmpty()) min = val;
//        else min = Math.min(val, st.peek().y);
//
//        st.push(new Pair(val, min));
//    }
//
//    public void pop() {
//        st.pop();
//    }
//
//    public int top() {
//        return st.peek().x;
//    }
//
//    public int getMin() {
//        return st.peek().y;
//    }


//    --------------->Second method < --------------------------------------


    private Stack<Integer> s1;
    private Stack<Integer> s2;

    public MinStack() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public void push(int val) {
        s1.push(val);
        if (s2.isEmpty()) {
            s2.push(val);
        } else {
            s2.push(Math.min(val, s2.peek()));
        }
    }

    public void pop() {
        s1.pop();
        s2.pop();
    }

    public int top() {
        return s1.peek();
    }

    public int getMin() {
        return s2.peek();
    }



    //    -------------------------------------------------------------
    public static void main(String[] args) {

    }
}
