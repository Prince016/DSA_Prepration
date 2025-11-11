package LinkedList;

public class DeleteNodeInLL {
    private ListNode head;

    public class ListNode {
        int val;
        ListNode next;

        ListNode(int data) {
            this.val = data;
            this.next = null;
        }
    }

    public void addFirst(int data) {
        ListNode newNode = new ListNode(data);
        newNode.next = head;
        head = newNode;
    }

    public void deleteNode(ListNode node) {
        if (node != null && node.next != null) {
            node.val = node.next.val;
            node.next = node.next.next;
        }
    }

    public void printList() {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DeleteNodeInLL dlObj = new DeleteNodeInLL();

        dlObj.addFirst(4);
        dlObj.addFirst(3);
        dlObj.addFirst(2);
        dlObj.addFirst(1);

        System.out.println("Original List:");
        dlObj.printList();

        ListNode nodeToDelete = dlObj.head;
        while (nodeToDelete != null && nodeToDelete.val != 2) {
            nodeToDelete = nodeToDelete.next;
        }

        if (nodeToDelete != null) {
            dlObj.deleteNode(nodeToDelete);
            System.out.println("After Deleting Node:");
            dlObj.printList();
        } else {
            System.out.println("Node with value 2 not found");
        }
    }
}