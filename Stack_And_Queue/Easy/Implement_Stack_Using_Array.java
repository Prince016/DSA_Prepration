package Stack_And_Queue.Easy;

public class Implement_Stack_Using_Array {


    public static class Stack {
        int size = 10000;
        int[] arr = new int[size];
        int top = -1;


        public void push(int x) {
            top++;
            arr[top] = x;
        }

        public int pop() {
            int x = arr[top];
            top--;
            return x;
        }

        public int top() {
            return arr[top];
        }

        public int size() {
            return top + 1;
        }
    }

    public static void main(String[] args) {

        Stack stack = new Stack();

        stack.push(6);
        stack.push(3);
        stack.push(7);
        System.out.println("Top of the stack before deleting any element " + stack.top());
        System.out.println("Size of the stack before deleting any element " + stack.size());
        System.out.println("The element deleted is " + stack.pop());
        System.out.println("Size of the stack after deleting an element " + stack.size());
        System.out.println("Top of the stack after deleting an element " + stack.top());
    }
}
