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


    //    -----------> deleting the kth node of the  double LL  <----------
    public ListNode deleteKthNode(ListNode head, int k) {
        if (head == null) {
            return null;
        }
        int cnt = 0;
        ListNode current = head;
        while (current != null) {
            cnt++;
            if (cnt == k) break;
            current = current.next;
        }
        ListNode prev = current.prev;
        ListNode front = current.next;

        if (prev == null && front == null) {
            return null;
        } else if (prev == null) {
            deleteHeadNode(head);
        } else if (front == null) {
            deleteTailNode(head);
        }

        prev.next = front;
        front.prev = prev;

        current.next = null;
        current.prev = null;
        return head;
    }

    //    -----------> deleting the tail of the  double LL  <----------
    public ListNode deleteTailNode(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next.prev = null;
        current.next = null;
        return head;
    }


    //    -----------> deleting the tail of the  double LL  <----------
    public void deleteGivenNode(ListNode head) {
        ListNode prev = head.prev;
        ListNode front = head.next;

        if (front == null) {
            prev.next = null;
            head.prev = null;
            return;
        }

        prev.next = front;
        front.prev = prev;

        head.next = head.prev = null;
    }


    //    -----------> Insertion  of value before  Head in the  double LL  <----------
    public ListNode inseartAtBeforeHeadNode(ListNode head, int val) {
        ListNode newNode = new ListNode(val, head, null);
        head.prev = newNode;

        return newNode;
    }

    //    -----------> Insertion At Middle in the  double LL  <----------
    public ListNode inseartAtMiddleNode(ListNode head, int val) {
        ListNode newNode = new ListNode(val, head, null);
        head.prev = newNode;

        return head;
    }


    //    -----------> Insertion of value  At the  Kth position  in the  double LL  <----------
    public ListNode inseartAtKthNode(ListNode head, int k, int val) {
        if (k == 1) {
            return inseartAtBeforeHeadNode(head, val);
        }
        ListNode current = head;
        int count = 0;
        while (current != null) {
            count++;
            if (count == k) break;
            current = current.next;
        }
        ListNode prev = current.prev;
        ListNode newNode = new ListNode(val, current, prev);
        prev.next = newNode;
        current.prev = newNode;

        return head;
    }

    //    -----------> Insertion of value before Last node in the  double LL  <----------
    public ListNode inseartAtBeforeLastNode(ListNode head, int val) {
        if (head.next == null) {
//            ListNode newNode = new ListNode(val, head, null);
//            either upper vala ya niche vala
            return inseartAtBeforeHeadNode(head, val);
        }
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
        }
        ListNode prev = tail.prev;
        ListNode newNode = new ListNode(val, tail, prev);

        prev.next = newNode;
        tail.prev = newNode;


        return head;
    }

    //    -----------> Insertion of node before node  in the  double LL  <----------
    public ListNode inseartBeforeNode(ListNode node, int val) {
        ListNode previousNode = node.prev;
        ListNode newNode = new ListNode(val, node, previousNode);
        previousNode.next = newNode;
        node.prev = newNode;
        return node;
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
        int[] arr = {1, 3, 4, 5, 6};
        dllObj.head1 = dllObj.convertArr2Dll(arr);
        System.out.println("Original  List of head1  :");
        dllObj.printList(dllObj.head1);

//        ------< Delete the head node  >------------
//        [1,2,3,4,5,6]
//        dllObj.head1 = dllObj.deleteHeadNode(dllObj.head1);
//        System.out.println("After Removing from head node:");
//        dllObj.printList(dllObj.head1);


        //        ------< Delete the Tail node  >------------
//        [1,2,3,4,5,6]
//        dllObj.head1 = dllObj.deleteTailNode(dllObj.head1);
//        System.out.println("After Removing from Tail from List:");
//        dllObj.printList(dllObj.head1);


        //        ------< Delete the Tail node  >------------
//        [1,2,3,4,5,6]
//        dllObj.head1 = dllObj.deleteKthNode(dllObj.head1, 3);
//        System.out.println("After Removing Kth node from List:");
//        dllObj.printList(dllObj.head1);


        //        ------< Inseart At Before head position  >------------
//        [1,2,3,4,5,6]
//        dllObj.head1 = dllObj.inseartAtBeforeHeadNode(dllObj.head1, 0);
//        System.out.println("After adding before head node in List:");
//        dllObj.printList(dllObj.head1);


        //        ------< Inseart At Before last position  >------------
//        [1,2,3,4,5,7] -> output 1,2,3,4,5,6,7
//        dllObj.head1 = dllObj.inseartAtBeforeLastNode(dllObj.head1, 6);
//        System.out.println("After adding before Last node in List:");
//        dllObj.printList(dllObj.head1);

        //        ------< Inseart the value  At Kth position  >------------
//        [1,3,4,5,7] -> output 1,2,3,4,5,6
//        dllObj.head1 = dllObj.inseartAtKthNode(dllObj.head1, 2, 2);
//        System.out.println("After adding Kth position in List:");
//        dllObj.printList(dllObj.head1);


        //        ------< Inseart  the node before the given node   >------------
//        [1,3,4,5,7] -> output 1,2,3,4,5,6
        dllObj.head1 = dllObj.inseartBeforeNode(dllObj.head1, 2);
        System.out.println("After adding Kth position in List:");
        dllObj.printList(dllObj.head1);


    }
}
