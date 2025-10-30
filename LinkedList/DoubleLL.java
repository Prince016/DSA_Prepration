package LinkedList;

public class DoubleLL {
    public ListNode head1;
    public ListNode head2;

    public class ListNode {
        int val;
        ListNode next;
        ListNode prev;

        ListNode(int data) {
            this.val = data;
            this.next = null;
            this.prev = null;
        }

        ListNode(int data, ListNode nex1, ListNode prev1) {
            this.val = data;
            this.next = nex1;
            this.prev = prev1;
        }
    }

    //    -----------> converting the array to double LL  <----------
    public ListNode convertArr2Dll(int[] arr) {
        ListNode head = new ListNode(arr[0]);
        ListNode prev = head;

        for (int i = 1; i < arr.length; i++) {
            ListNode current = new ListNode(arr[i], null, prev);
            prev.next = current;
            prev = current;
        }
        return head;
    }

    //    -----------> deleting the head of the  double LL  <----------
    public ListNode deleteHeadNode(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode current = head;
        head = head.next;
        head.prev = null;

        current.next = null;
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
        DoubleLL dllObj = new DoubleLL();

        //        ------< converting the array to double LL >------------
//        [1,2,3,4,5]
        int[] arr = {1, 2, 3, 4, 5, 6,};
        dllObj.head1 = dllObj.convertArr2Dll(arr);
        System.out.println("Original  List of head1  :");
        dllObj.printList(dllObj.head1);

//        ------< Delete the head node  >------------
//        [1,2,3,4,5,6]
        dllObj.head1 = dllObj.deleteHeadNode(dllObj.head1);
        System.out.println("After Removing from Nth from End:");
        dllObj.printList(dllObj.head1);


    }
}
