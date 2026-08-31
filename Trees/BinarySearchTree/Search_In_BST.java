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
    static int count = 0;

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

    //    ------------> Validate Binary Search Tree <--------------
    public static boolean isValidBST(TreeNode root) {
        return is_Valid_BST(root, Long.MIN_VALUE, Long.MAX_VALUE);

    }

    public static boolean is_Valid_BST(TreeNode node, Long min, Long max) {
        if (node == null) return true;
        if (min >= node.val || max <= node.val) return false;
        return is_Valid_BST(node.left, min, (long) node.val) && is_Valid_BST(node.right, (long) node.val, max);
    }

    //    ---------------> Lowest Common Ancestor of a Binary Search Tree -------<
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return root;
        int curr = root.val;
//        if both of them lie on the right
        if (curr < p.val && curr < q.val) return lowestCommonAncestor(root.right, p, q);
//        if both of them lie on the left
        if (curr > p.val && curr > q.val) return lowestCommonAncestor(root.left, p, q);
        return root;
    }

    //    ---------------> Construct Binary Search Tree from Preorder Traversal <---------
    public static TreeNode bstFromPreorder(int[] preorder) {
        return buildBST(preorder, Integer.MAX_VALUE, new int[]{0});
    }

    public static TreeNode buildBST(int[] preorder, int upperBound, int[] i) {
        if (i[0] == preorder.length || preorder[i[0]] > upperBound) return null;
        TreeNode root = new TreeNode(preorder[i[0]++]);
        root.left = buildBST(preorder, root.val, i);
        root.right = buildBST(preorder, upperBound,i);
        return root;
    }


//    ----------------> Main Method <--------------------

    public static void main(String[] args) {

        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);


        // Create a sample binary tree
        //     -10
        //    /    \
        //   9     20
        //         / \
        //       15   7
        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);


        // Create a sample binary tree
        //       10
        //    /     \
        //   20      30
        //  / \     / \
        // 40  60  90  100
        TreeNode root3 = new TreeNode(10);
        root3.left = new TreeNode(20);
        root3.right = new TreeNode(30);
        root3.left.left = new TreeNode(40);
        root3.left.right = new TreeNode(60);
        root3.right.left = new TreeNode(90);
        root3.right.right = new TreeNode(100);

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
//        System.out.println("Kth Smallest Element -> " + kthSmallest2(root, 1));


        //        -----------------> Validate Binary Search Tree <---------------
//        System.out.println("Validate Binary Search Tree -> " + isValidBST(root));


        //    ---------------> Lowest Common Ancestor of a Binary Search Tree -------<
//        TreeNode p =  root3.left.left;
//        TreeNode q =  root3.right.right;
//
//        System.out.println("Result --> " + lowestCommonAncestor(root3, p, q));

        //    ---------------> Construct Binary Search Tree from Preorder Traversal <---------


    }
}
