package LinkedList;

public class InseartHead {
    public ListNode head1;

    public class ListNode {
        int val;
        ListNode next;

        ListNode(int data) {
            this.val = data;
            this.next = null;
        }

        ListNode(int data, ListNode nex1) {
            this.val = data;
            this.next = nex1;
        }
    }

    public ListNode insertAtHead(ListNode head, int X) {

        ListNode newNode = new ListNode(X);
        newNode.next = head;
        head = newNode;

        return head;

//        ListNode newNode = new ListNode(X, head);
//        return newNode;
    }

    public void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        InseartHead dlObj = new InseartHead();

        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 4);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 3);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 2);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 1);


        System.out.println("Original List:");
        dlObj.printList(dlObj.head1);

        System.out.println("After List:");
        dlObj.printList(dlObj.head1);
    }
}
