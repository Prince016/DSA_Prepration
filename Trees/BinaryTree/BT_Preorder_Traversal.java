
package Trees.BinaryTree;


import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    // Constructor to initialize
    // the node with a value
    TreeNode(int val) {
        this.val = val;
        left = null;
        right = null;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class BT_Preorder_Traversal {

    //====================================================
    //-------------> PreOrder Traversal  <-----------------
    //====================================================
    public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        preOrder(root, list);
        return list;
    }

    public static void preOrder(TreeNode root, List<Integer> list) {
        if (root == null) return;

        list.add(root.val);
        preOrder(root.left, list);
        preOrder(root.right, list);
    }


    //===================================================
    //-------------> InOrder Traversal  <-----------------
    //====================================================
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inOrder(root, list);
        return list;
    }

    public static void inOrder(TreeNode root, List<Integer> list) {
        if (root == null) return;

        inOrder(root.left, list);
        list.add(root.val);
        inOrder(root.right, list);
    }


    //===================================================
    //-------------> PostOrder Traversal  <-----------------
    //====================================================

    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        postOrder(root, list);
        return list;
    }

    public static void postOrder(TreeNode root, List<Integer> list) {
        if (root == null) return;

        postOrder(root.left, list);
        postOrder(root.right, list);
        list.add(root.val);
    }


    //===================================================
    //--------------------> Printing the List <-----------------
    //====================================================
    public static void printList(List<Integer> list) {
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i != list.size() - 1) System.out.print(", ");
        }
        System.out.println("]");
    }


    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);


        //-----------------------> PreOrder Traversal  <--------------
//        List<Integer> result = preorderTraversal(root);
//        printList(result);


        //-----------------------> PreOrder Traversal  <--------------
//        List<Integer> result = inorderTraversal(root);
//        printList(result);


        //-----------------------> PreOrder Traversal  <--------------
        List<Integer> result = postorderTraversal(root);
        printList(result);

    }
}
