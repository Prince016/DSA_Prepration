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

    //    -------------<Remove the Nth node from the last > ---------------
    public ListNode removeNthFromEnd(ListNode head, int n) {


        return head;
    }

    //    -------------<Delete the last node > ---------------
    public ListNode deleteLastNOde(ListNode head) {
         if(head==null){
             return null;
         }

         ListNode current = head;
         while(current.next.next!=null){
             current=current.next;
         }
         current.next=null;

        return head;
    }


    //  Question:   Given the head of a sorted linked list, delete all duplicates such that each element appears only once.
    //              Return the linked list sorted as well.
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }


    //    -------------------------------
    public ListNode removeElements(ListNode head, int val) {
        ListNode newNode= new ListNode(0);
        newNode.next=head;
        ListNode current = newNode;

        while (current.next != null) {
            if (current.next.val == val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }


    //--------------< Printing the elments line by line >------------------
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

        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 6);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 5);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 4);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 3);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 6);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 2);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 1);

        System.out.println("Original List:");
        dlObj.printList(dlObj.head1);

//        ------< removeNthFromEnd >------------
//        [1,2,3,4,5]
//        dlObj.head1 = dlObj.removeNthFromEnd(dlObj.head1, 2);
//        System.out.println("After Removing from Nth from End:");
//        dlObj.printList(dlObj.head1);


        //---------------< Remove the duplicates from the sorted list >----------------------
//         [1,2,2,3,4,5]
//        dlObj.head1 = dlObj.deleteDuplicates(dlObj.head1);
//        System.out.println("After Removing Duplicates:");
//        dlObj.printList(dlObj.head1);

        //---------------< Remove the Elements from the  list which is equal to val >----------------------
//         [1,2,6,3,4,5,6] , 6
//        dlObj.head1 = dlObj.removeElements(dlObj.head1,6);
//        System.out.println("After Removing Duplicates:");
//        dlObj.printList(dlObj.head1);


        //---------------< Delete the last node  >----------------------
//         [1,2,6,3,4,5,6]
        dlObj.head1 = dlObj.deleteLastNOde(dlObj.head1);
        System.out.println("After deleting Last NOde :");
        dlObj.printList(dlObj.head1);


    }
}
