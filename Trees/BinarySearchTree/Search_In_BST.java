package Trees.BinarySearchTree;


import java.util.ArrayList;
import java.util.Collections;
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


public class Search_In_BST {
    static int result = 0;
    static int count =0;

    //    -------------> Search In BST <---------------------------------------------------------------
    public static TreeNode searchBST(TreeNode root, int val) {

        while (root != null && root.val != val) {
            root = val < root.val ? root.left : root.right;
        }
        return root;
    }

    //    -------------> Floor And  Ceil in  BST  <----------------------------------------------------
//      Floor Value Node: Node with the greatest data lesser than or equal to the key value.
//      Ceil Value Node: Node with the smallest data larger than or equal to the key value.
    public static List<Integer> floorCeilOfBST(TreeNode root, int key) {
        List<Integer> result = new ArrayList<>();

        int floorAns = floorBST(root, key);
        int ceilAns = ceilBST(root, key);
        result.add(floorAns);
        result.add(ceilAns);

        return result;
    }

    public static int ceilBST(TreeNode root, int key) {
        int ceil = -1;
        while (root != null) {
            if (key == root.val) {
                ceil = root.val;
                return ceil;
            }
            if (key > root.val) {
                root = root.right;
            } else {
                ceil = root.val;
                root = root.left;
            }
        }

        return ceil;
    }

    public static int floorBST(TreeNode root, int key) {
        int floor = -1;
        while (root != null) {
            if (key == root.val) {
                floor = root.val;
                return floor;
            }
            if (key < root.val) {
                root = root.left;
            } else {
                floor = root.val;
                root = root.right;
            }
        }
        return floor;
    }

    //    ----------------------> Insert In BST <---------------------------------------------------------
    public static TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);

        TreeNode curr = root;
        while (true) {
            if (curr.val <= val) {
                if (curr.right != null) {
                    curr = curr.right;
                } else {
                    curr.right = new TreeNode(val);
                    break;
                }
            } else {
                if (curr.left != null) {
                    curr = curr.left;
                } else {
                    curr.left = new TreeNode(val);
                    break;
                }
            }
        }
        return root;
    }

    //    ----------------------> Delete In BST <------------------------------------------------------------
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (root.val == key) return helper(root);
        TreeNode curr = root;
        while (root != null) {
            if (root.val > key) {
                if (root.left != null && root.left.val == key) {
                    root.left = helper(root.left);
                    break;
                } else {
                    root = root.left;
                }
            } else {
                if (root.right != null && root.right.val == key) {
                    root.right = helper(root.right);
                    break;
                } else {
                    root = root.right;
                }
            }
        }
        return curr;
    }

    public static TreeNode helper(TreeNode root) {
        if (root.left == null) return root.right;
        else if (root.right == null) return root.left;
        else {
            TreeNode rightChild = root.right;
            TreeNode leftLastRight = findLastRight(root.left);
            leftLastRight.right = rightChild;
            return root.left;
        }
    }

    public static TreeNode findLastRight(TreeNode root) {
        if (root.right == null) {
            return root;
        }
        return findLastRight(root.right);
    }

    //    -----------------> Kth Smallest node <-------------------------------------------------------------------
    public static int kthSmallest(TreeNode root, int k) {
        if (root == null) return root.val;
        List<Integer> list = new ArrayList<>();
        inOrder(root, list);
        int result = list.get(k - 1);
        return result;
    }

    public static void inOrder(TreeNode root, List<Integer> list) {
        if (root == null) return;

        inOrder(root.left, list);
        list.add(root.val);
        inOrder(root.right, list);
    }

    //  ----->   Optmized way
    public static int kthSmallest2(TreeNode root, int k) {

        inOrder2(root, k);
        return result;
    }

    public static void inOrder2(TreeNode root, int k) {
        if (root == null) return;

        inOrder2(root.left, k);
        ++count;
        if (count == k) {
            result = root.val;
            return;
        }
        inOrder2(root.right, k);
    }

//    ----------------> Main Method <--------------------

    public static void main(String[] args) {

        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        //----------------------->Search in BST <--------------
//        TreeNode result = searchBST(root, 4);
//        System.out.println(result != null ? "Result: -> " + result.val : "Not Found");


        //    -------------> Floor And  Ceil in  BST  <-----------------
//        System.out.println("Floor and Ceil value ");
//        List<Integer> result = floorCeilOfBST(root, 5);
//
//        for (Integer level : result) {
//            System.out.print(level + ", ");
//        }


//        -----------------> Kth Smallest Element <---------------
        System.out.println("Kth Smallest Element -> " + kthSmallest2(root, 1));


    }
}
