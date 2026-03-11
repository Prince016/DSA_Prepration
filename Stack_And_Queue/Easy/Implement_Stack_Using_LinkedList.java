package Stack_And_Queue.Easy;

public class Implement_Stack_Using_LinkedList {

    StackNode top;
    int size;

    private class StackNode {
        int data;
        StackNode next;

        StackNode(int d) {
            data = d;
            next = null;
        }
    }

    public Implement_Stack_Using_LinkedList() {
        this.top = null;
        this.size = 0;
    }

    public void push(int x) {
        StackNode newNode = new StackNode(x);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public int pop() {
        StackNode lastData = top;
        top = top.next;
        lastData.next = null;
        return lastData.data;
    }

    public int top() {

        return top.data;
    }

    public int size() {
        return size;
    }

    public boolean stackIsEmpty() {
        return top == null;
    }

    public void printStack() {
        StackNode current = top;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Implement_Stack_Using_LinkedList s = new Implement_Stack_Using_LinkedList();
        s.push(10);
        s.push(20);
        s.printStack();
        System.out.println("Element popped " + s.pop());
        System.out.println("Element Top " + s.top());
        System.out.println("Stack size: " + s.size());
        System.out.println("Stack is empty or not: " + s.stackIsEmpty());
    }
}
