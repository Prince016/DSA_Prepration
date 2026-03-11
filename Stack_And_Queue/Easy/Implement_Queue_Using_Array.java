package Stack_And_Queue.Easy;

public class Implement_Queue_Using_Array {

    public static class Queue {
        int size = 10000;
        int[] arr = new int[size];
        int start, end = -1, currSize = 0;


        public void push(int x) {
            if (currSize == size) return;
            if (end == -1) {
                start = 0;
                end = 0;
            } else {
                end = (end + 1) % size;
            }
            arr[end] = x;
            currSize++;
        }

        public int pop() {

            if (start == -1) {
                return -1;
            }
            int x = arr[start];
            if (currSize == 1) {
                start = -1;
                end = -1;
            } else {
                start = (start + 1) % size;
            }
            currSize--;
            return x;
        }

        public int top() {
            return arr[start];
        }

        public int size() {
            return currSize;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.push(4);
        q.push(14);
        q.push(24);
        q.push(34);
        System.out.println("The peek of the queue before deleting any element " + q.top());
        System.out.println("The size of the queue before deletion " + q.size());
        System.out.println("The first element to be deleted " + q.pop());
        System.out.println("The peek of the queue after deleting an element " + q.top());
        System.out.println("The size of the queue after deleting an element " + q.size());
    }
}
