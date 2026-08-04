package LinkedList;

import java.util.Stack;

public class InseartHead {
    public ListNode head1;
    public ListNode head2;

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
        if (head.next == null) {
            return null;
        }
        ListNode dummy = new ListNode(0, head);

        ListNode slow = dummy;
        ListNode fast = dummy;

        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;
        // ---------- if we wanted to delete the first node we need to change the head so instead of this we can write like below
        return dummy.next;
    }

    //    -------------<Delete the last node > ---------------
    public ListNode deleteLastNOde(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;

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


    //    -------------< Remove the elment that is equal to the val > ------------------
    public ListNode removeElements(ListNode head, int val) {
        ListNode newNode = new ListNode(0);
        newNode.next = head;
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

    //   -------------------< Printing the list in the reverse order >-----------------
    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
//        -----< iterative approach >---------
//        ListNode previous = head;
//        tListNode current = head.nex;
//        while (current != null) {
//            ListNode nextNode = currnt.next;
//            current.next = previous;
//
//            previous = current;
//            current = nextNode;
//        }
//        head.next = null;
//        head = previous;
//
//        return head;


//        ----------> Recurrsive Approach <---------------
        ListNode newNode = reverseList(head.next);
        head.next.next = head;
        head.next = null;

        return newNode;
    }


    //    -----------< Find the middle element of the List >-------------
    public static ListNode findMiddle(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }
        ListNode fastPtr = head;
        ListNode slowPtr = head;
        while (fastPtr.next != null && fastPtr.next.next != null) {
            fastPtr = fastPtr.next.next;
            slowPtr = slowPtr.next;
        }

        return slowPtr;
    }

    //    -----------> Check the List is Palindrome or not <--------------------
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        ListNode middle = findMiddle(head);
        ListNode secondList = reverseList(middle.next);

        ListNode current = head;
        while (secondList != null) {
            if (current.val != secondList.val) {
                return false;
            }
            current = current.next;
            secondList = secondList.next;
        }
        return true;
    }

    //    -----------> Check the List is Palindrome or not <--------------------
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        ListNode first = headA;
        ListNode second = headB;
        while (first != second) {
            first = first.next;
            second = second.next;

            if (first == second) {
                return first;
            }
            if (first == null) {
                first = headB;
            }
            if (second == null) {
                second = headA;
            }
        }
        return first;
    }

    //    -------------> Add two numbers <---------------
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode newNode = new ListNode(0);
        ListNode current = newNode;
        int carry = 0, total = 0;

//        while(l1!=null || l2!=null || carry!=0){
        while (l1 != null || l2 != null) {
            total = carry;
            if (l1 != null) {
                total += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                total += l2.val;
                l2 = l2.next;
            }
            int r = total % 10;
            carry = total / 10;
            newNode.next = new ListNode(r);
            newNode = newNode.next;
        }
        return current.next;
    }

    //    -------------> detect a cycle <---------------
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

//        while (fast.next != null && fast.next.next != null) {
//            if (fast.val == slow.val) {
//                return true;
//            }
//            fast = fast.next.next;
//            slow = slow.next;
//        }

//        better version
        while (fast != null && fast.next != null) {
            if (fast == slow) {
                return true;
            }
            fast = fast.next.next;
            slow = slow.next;
        }
        return false;
    }


    //    --------------------> Finding the node where the loop is started  <-------------------
    public ListNode detectNodeOfCycle(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }


    //    --------------------> Odd Eve
    //    en Linked List  <-------------------
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode current = head;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (current.next != null && current.next.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
            current = current.next;
        }

        odd.next = evenHead;
        return head;
    }


    //    -------------------->Sort the Linked List  <-------------------
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode mid = slow.next;
        slow.next = null;

        ListNode left = sortList(head);
        ListNode right = sortList(mid);

        return mergeTwoSortedLinkedLists(left, right);
    }

    public ListNode mergeTwoSortedLinkedLists(ListNode l1, ListNode l2) {

        ListNode newNode = new ListNode(0);
        ListNode current = newNode;

        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }
            current = current.next;
        }

        if (l1 != null) {
            current.next = l1;
        }

        if (l2 != null) {
            current.next = l2;
        }

        return newNode.next;
    }


//    ------------------------------------------------------
//    -----------> Stack Questions <-----------------
//    ------------------------------------------------------

    //   Reorder the List   L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …
    public static void reorderList(ListNode head) {

        if (head == null || head.next == null) {
            return;
        }

        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode reverseList = reverseList(slow.next);
        slow.next = null;

        ListNode curr = head;
        ListNode dummy = reverseList;

        while (curr != null && dummy != null) {
            ListNode temp1 = curr.next;
            curr.next = dummy;

            ListNode temp2 = dummy.next;
            dummy.next = temp1;

            curr = temp1;
            dummy = temp2;
        }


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

        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 4);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 3);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 2);
        dlObj.head1 = dlObj.insertAtHead(dlObj.head1, 1);

        System.out.println("Original List of Head 1:");
        dlObj.printList(dlObj.head1);

//        ---------> Second List <------------------------
        dlObj.head2 = dlObj.insertAtHead(dlObj.head2, 4);
        dlObj.head2 = dlObj.insertAtHead(dlObj.head2, 6);
        dlObj.head2 = dlObj.insertAtHead(dlObj.head2, 5);

//        System.out.println("Original List of Head 2:");
//        dlObj.printList(dlObj.head2);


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
//        dlObj.head1 = dlObj.deleteLastNOde(dlObj.head1);
//        System.out.println("After deleting Last NOde :");
//        dlObj.printList(dlObj.head1);


        //---------------< Reverse the List  >----------------------
//         [1,2,3,4,5]
//        dlObj.head1 = dlObj.reverseList(dlObj.head1);
//        System.out.println("After reversing the list :");
//        dlObj.printList(dlObj.head1);
//
//
// ---------------< Find middle element of the List  >----------------------
//         [1,2,3,4,5]
//        dlObj.head1 = dlObj.reverseList(dlObj.head1);
//        System.out.println("Middle Element :" + dlObj.findMiddle(dlObj.head1).val);


//        ---------------< Check teh String is Palindrom or not <-----------------
//        [1,2,2,1]
//        System.out.println("Result -> " + dlObj.isPalindrome(dlObj.head1));


        //        ---------------< Intersection of the two list <-----------------
//        [1,2,2,1]
//        System.out.println("Result -> " + dlObj.getIntersectionNode(dlObj.head1));

//        -----------< Adding of two numbers >---------------
//        [2,4,3]  , [5,6,4]
//        dlObj.head1 = dlObj.addTwoNumbers(dlObj.head1, dlObj.head2);
//        System.out.println("After Adding numbers of  the two list :");
//        dlObj.printList(dlObj.head1);


        //        ---------------< Detect a cycle <-----------------
//        [3,2,0,-4], pos = 1
//        System.out.println("Result -> " + dlObj.hasCycle(dlObj.head1));

        //        -----------<Odd Even Linked List means first all the nodes are of odd and then even >---------------
//        [1,2,3,4,5] -> [1,3,5,2,4]
//        dlObj.head1 = dlObj.oddEvenList(dlObj.head1);
//        System.out.println("After Odd Even Linked List :");
//        dlObj.printList(dlObj.head1);


        //        -----------<Odd Even Linked List means first all the nodes are of odd and then even >---------------
//        [1,3,2,5,4] -> [1,3,5,2,4]
//        dlObj.head1 = dlObj.sortList(dlObj.head1);
//        System.out.println("After Sorting Linked List :");
//        dlObj.printList(dlObj.head1);


//    ------------------------------------------------------
//    -----------> Stack Questions <-----------------
//    ------------------------------------------------------
//        [1,2,3,4] -> [1,4,2,3]
//        dlObj.head1 = dlObj.reorderList(dlObj.head1);
        dlObj.reorderList(dlObj.head1);
        System.out.println("After Reorder Linked List :");
        dlObj.printList(dlObj.head1);


    }
}
