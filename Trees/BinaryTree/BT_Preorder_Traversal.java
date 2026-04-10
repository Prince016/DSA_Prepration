
package Trees.BinaryTree;


import java.util.*;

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

    //-------------> Iterative approach <---------
    public List<Integer> preorderTraversal2(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            root = stack.pop();
            result.add(root.val);
            if (root.right != null) stack.push(root.right);
            if (root.left != null) stack.push(root.left);
        }
        return result;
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

    //-------------> Iterative approach <---------
    public List<Integer> inorderTraversal2(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = root;
        while (true) {
            if (node != null) {
                stack.push(node);
                node = node.left;
            } else {
                if (stack.isEmpty()) break;
                node = stack.pop();
                result.add(node.val);
                node = node.right;
            }
        }
        return result;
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

    //-------------> Iterative approach Using 2 Stack <---------
    public List<Integer> postorderTraversa2(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> s1 = new Stack<>();
        Stack<TreeNode> s2 = new Stack<>();
        if (root == null) return result;
        s1.add(root);
        while (!s1.isEmpty()) {
            root = s1.pop();
            s2.add(root);
            if (root.left != null) s1.add(root.left);
            if (root.right != null) s1.add(root.right);
        }

        while (!s2.isEmpty()) {
            result.add(s2.pop().val);
        }
        return result;
    }


    //-------------> Iterative approach Using 1 Stack <---------
    public List<Integer> postorderTraversa3(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        if (root == null) return result;
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {

            if (curr != null) {
                stack.add(curr);
                curr = curr.left;
            } else {
                TreeNode temp = stack.peek().right;
                if (temp == null) {
                    temp = stack.peek();
                    stack.pop();
                    result.add(temp.val);
                    while (!stack.isEmpty() && temp == stack.peek().right) {
                        temp = stack.peek();
                        stack.pop();
                        result.add(temp.val);
                    }
                } else {
                    curr = temp;
                }
            }
        }

        return result;
    }

    //===================================================
    //------------->Level Order Traversal  <-----------------
    //====================================================
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            ans.add(level);
        }

        return ans;
    }


    //====================================================
    //------------->Height of the Binary Tree  <-----------------
    //====================================================

    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;

        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);

        return 1 + Math.max(lh, rh);
    }

    //====================================================
    //------------->Check if the Binary Tree is Balanced Binary Tree  <-----------------
    //====================================================
    public static boolean isBalanced(TreeNode root) {

        return dfsHeight(root) != -1;
    }

    public static int dfsHeight(TreeNode root) {
        if (root == null) return 0;

        int lh = dfsHeight(root.left);
        if (lh == -1) return -1;
        int rh = dfsHeight(root.right);
        if (rh == -1) return -1;

        if (Math.abs(lh - rh) > 1) return -1;

        return 1 + Math.max(lh, rh);
    }


    //------------->Diameter of the Binary Tree  <-----------------

    public static int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        int[] dia = new int[1];
        treeHeight(root, dia);
        return dia[0];
    }

    public static int treeHeight(TreeNode root, int[] dia) {
        if (root == null) return 0;

        int lh = treeHeight(root.left, dia);
        int rh = treeHeight(root.right, dia);

        dia[0] = Math.max(dia[0], lh + rh);
        return 1 + Math.max(lh, rh);
    }


// -------------------   Same Tree ------------------------

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return (p == q);

        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    // -------------------   Maximum Path Sum ------------------------

    public static int maxPathSum(TreeNode root) {

        int[] maxValue = new int[1];
        maxValue[0] = Integer.MIN_VALUE;
        maxPath(root, maxValue);
        return maxValue[0];
    }

    public static int maxPath(TreeNode root, int[] maxValue) {
        if (root == null) return 0;
        int lh = Math.max(0,maxPath(root.left, maxValue));
        int rh = Math.max(0,maxPath(root.right, maxValue));
        maxValue[0] = Math.max(maxValue[0], (root.val + lh + rh));
        return root.val + Math.max(lh, rh);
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

        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);


        //-----------------------> PreOrder Traversal  <--------------
//        System.out.println("PreOrder Traversal of Tree:");
//        List<Integer> result = preorderTraversal(root);
//        printList(result);


        //-----------------------> InOrder Traversal  <--------------
//        System.out.println("InOrder Traversal of Tree:");
//        List<Integer> result = inorderTraversal(root);
//        printList(result);


        //-----------------------> Post Order Traversal  <--------------
//        System.out.println("Post Traversal of Tree:");
//        List<Integer> result = postorderTraversal(root);
//        printList(result);

        //-----------------------> Level Order Traversal  <--------------
//        List<List<Integer>> result = levelOrder(root);
//        System.out.println("Level Order Traversal of Tree:");
//        for (List<Integer> level : result) {
//            System.out.print(level + ", ");
//        }

        //-----------------------> Height of binary Tree  <--------------
//        System.out.println("height of Binary tree -> " + maxDepth(root));

        //----------------------->Check if the Binary Tree is Balanced Binary Tree  <--------------
//        System.out.println("Result  -> " + isBalanced(root));


        //-----------------------> Diameter  of binary Tree  <--------------
//        System.out.println("Diamter  of Binary tree -> " + diameterOfBinaryTree(root));


        //-----------------------> Same Tree or not   <--------------
//        System.out.println(" Same Tree or not -> " + isSameTree(root, root));

        //-----------------------> Maximum Path Sum   <--------------
        System.out.println(" Maximum Path Sum -> " + maxPathSum(root2));


    }
}
