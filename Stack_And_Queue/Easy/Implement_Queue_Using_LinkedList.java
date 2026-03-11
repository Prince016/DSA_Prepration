package Stack_And_Queue.Easy;

public class Implement_Queue_Using_LinkedList {

    QueueNode Front = null, Rear = null;
    int size = 0;

    private class QueueNode {
        int val;
        QueueNode next;

        QueueNode(int data) {
            val = data;
            next = null;
        }
    }

    public void push(int x) {
        QueueNode newNode = new QueueNode(x);

        if (Front == null) {
            Front = newNode;
            Rear = newNode;
        } else {
            Rear.next = newNode;
        }
        size++;
    }

    public int pop() {
        QueueNode FirstNode = Front;
        Front = Front.next;
        size--;
        return FirstNode.val;

    }

    public int peek() {

        return Front.val;
    }

    public int size() {
        return size;
    }

    public boolean Empty() {
        return Front == null;
    }

    public static void main(String[] args) {

        Implement_Queue_Using_LinkedList Q = new Implement_Queue_Using_LinkedList();
        Q.push(10);
        Q.push(20);
        Q.push(30);
        Q.push(40);
        Q.push(50);
        System.out.println("Removing the element " + Q.pop());
        System.out.println("The size of the Queue is " + Q.size);
        System.out.println("The Peek element of the Queue is " + Q.peek());
    }

}
