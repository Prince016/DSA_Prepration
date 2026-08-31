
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

class Pair {
	int line;
	TreeNode node;

	Pair(TreeNode node, int line) {
		this.node = node;
		this.line = line;
	}

}

public class BT_Preorder_Traversal {

	// ====================================================
	// -------------> PreOrder Traversal <-----------------
	// ====================================================
	public static List<Integer> preorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		preOrder(root, list);
		return list;
	}

	public static void preOrder(TreeNode root, List<Integer> list) {
		if (root == null)
			return;

		list.add(root.val);
		preOrder(root.left, list);
		preOrder(root.right, list);
	}

	// -------------> Iterative approach <---------
	public List<Integer> preorderTraversal2(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		if (root == null)
			return result;
		Stack<TreeNode> stack = new Stack<>();
		stack.add(root);
		while (!stack.isEmpty()) {
			root = stack.pop();
			result.add(root.val);
			if (root.right != null)
				stack.push(root.right);
			if (root.left != null)
				stack.push(root.left);
		}
		return result;
	}

	// ===================================================
	// -------------> InOrder Traversal <-----------------
	// ====================================================
	public static List<Integer> inorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		inOrder(root, list);
		return list;
	}

	public static void inOrder(TreeNode root, List<Integer> list) {
		if (root == null)
			return;

		inOrder(root.left, list);
		list.add(root.val);
		inOrder(root.right, list);
	}

	// -------------> Iterative approach <---------
	public List<Integer> inorderTraversal2(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		Stack<TreeNode> stack = new Stack<>();
		TreeNode node = root;
		while (true) {
			if (node != null) {
				stack.push(node);
				node = node.left;
			} else {
				if (stack.isEmpty())
					break;
				node = stack.pop();
				result.add(node.val);
				node = node.right;
			}
		}
		return result;
	}

	// ===================================================
	// -------------> PostOrder Traversal <-----------------
	// ====================================================

	public static List<Integer> postorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		postOrder(root, list);
		return list;
	}

	public static void postOrder(TreeNode root, List<Integer> list) {
		if (root == null)
			return;

		postOrder(root.left, list);
		postOrder(root.right, list);
		list.add(root.val);
	}

	// -------------> Iterative approach Using 2 Stack <---------
	public List<Integer> postorderTraversa2(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		Stack<TreeNode> s1 = new Stack<>();
		Stack<TreeNode> s2 = new Stack<>();
		if (root == null)
			return result;
		s1.add(root);
		while (!s1.isEmpty()) {
			root = s1.pop();
			s2.add(root);
			if (root.left != null)
				s1.add(root.left);
			if (root.right != null)
				s1.add(root.right);
		}

		while (!s2.isEmpty()) {
			result.add(s2.pop().val);
		}
		return result;
	}

	// -------------> Iterative approach Using 1 Stack <---------
	public List<Integer> postorderTraversa3(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		Stack<TreeNode> stack = new Stack<>();
		if (root == null)
			return result;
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

	// ===================================================
	// ------------->Level Order Traversal <-----------------
	// ====================================================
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

	// ====================================================
	// ------------->Height of the Binary Tree <-----------------
	// ====================================================

	public static int maxDepth(TreeNode root) {
		if (root == null)
			return 0;

		int lh = maxDepth(root.left);
		int rh = maxDepth(root.right);

		return 1 + Math.max(lh, rh);
	}

	// ====================================================
	// ------------->Check if the Binary Tree is Balanced Binary Tree
	// <-----------------
	// ====================================================
	public static boolean isBalanced(TreeNode root) {

		return dfsHeight(root) != -1;
	}

	public static int dfsHeight(TreeNode root) {
		if (root == null)
			return 0;

		int lh = dfsHeight(root.left);
		if (lh == -1)
			return -1;
		int rh = dfsHeight(root.right);
		if (rh == -1)
			return -1;

		if (Math.abs(lh - rh) > 1)
			return -1;

		return 1 + Math.max(lh, rh);
	}

	// ------------->Diameter of the Binary Tree <-----------------

	public static int diameterOfBinaryTree(TreeNode root) {
		if (root == null)
			return 0;
		int[] dia = new int[1];
		treeHeight(root, dia);
		return dia[0];
	}

	public static int treeHeight(TreeNode root, int[] dia) {
		if (root == null)
			return 0;

		int lh = treeHeight(root.left, dia);
		int rh = treeHeight(root.right, dia);

		dia[0] = Math.max(dia[0], lh + rh);
		return 1 + Math.max(lh, rh);
	}

// -------------------   Same Tree ------------------------

	public static boolean isSameTree(TreeNode p, TreeNode q) {
		if (p == null || q == null)
			return (p == q);

		return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
	}

	// ------------------- Maximum Path Sum ------------------------

	public static int maxPathSum(TreeNode root) {

		int[] maxValue = new int[1];
		maxValue[0] = Integer.MIN_VALUE;
		maxPath(root, maxValue);
		return maxValue[0];
	}

	public static int maxPath(TreeNode root, int[] maxValue) {
		if (root == null)
			return 0;
		int lh = Math.max(0, maxPath(root.left, maxValue));
		int rh = Math.max(0, maxPath(root.right, maxValue));
		maxValue[0] = Math.max(maxValue[0], (root.val + lh + rh));
		return root.val + Math.max(lh, rh);
	}

	// -------------> Zig Zag Traversal <-----------------

	public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
		List<List<Integer>> res = new ArrayList<>();
		if (root == null)
			return res;

		Queue<TreeNode> q = new LinkedList<>();
		q.add(root);
		boolean flag = false;

		while (!q.isEmpty()) {
			int size = q.size();
			List<Integer> level = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				TreeNode node = q.poll();
//                 used when the u take array not list ok
//                int index = flag ? i : size - 1 - i;
//                level.add(index, node.val);

				if (flag) {
					level.addFirst(node.val);
				} else {
					level.addLast(node.val);
				}
				if (node.left != null) {
					q.add(node.left);
				}
				if (node.right != null) {
					q.add(node.right);
				}
			}
			flag = !flag;
			res.add(level);
		}
		return res;
	}

	// -------------> Boundary Traversal <-----------------
	public static boolean isLeaf(TreeNode root) {
		return root.left == null && root.right == null;
	}

	public static void addLeftBoundary(TreeNode root, List<Integer> res) {
		TreeNode curr = root.left;
		while (curr != null) {
			if (!isLeaf(curr)) {
				res.add(curr.val);
			}
			if (curr.left != null) {
				curr = curr.left;
			} else {
				curr = curr.right;
			}
		}
	}

	public static void addRightBoundary(TreeNode root, List<Integer> res) {
		TreeNode curr = root.right;
		List<Integer> temp = new ArrayList<>();
		while (curr != null) {
			if (!isLeaf(curr)) {
				temp.add(curr.val);
			}
			if (curr.right != null) {
				curr = curr.right;
			} else {
				curr = curr.left;
			}
		}
		for (int i = temp.size() - 1; i >= 0; --i) {
			res.add(temp.get(i));
		}
	}

	public static void addLeaves(TreeNode root, List<Integer> res) {
		if (isLeaf(root)) {
			res.add(root.val);
			return;
		}
		if (root.left != null) {
			addLeaves(root.left, res);
		}
		if (root.right != null) {
			addLeaves(root.right, res);
		}
	}

	public static List<Integer> printBoundary(TreeNode root) {
		List<Integer> res = new ArrayList<>();
		if (root == null) {
			return res;
		}
		if (!isLeaf(root)) {
			res.add(root.val);
		}
		addLeftBoundary(root, res);
		addLeaves(root, res);
		addRightBoundary(root, res);

		return res;
	}

	// -------------> Top View of Binary Tree <----------------

	public static ArrayList<Integer> topView(TreeNode root) {

		ArrayList<Integer> res = new ArrayList<>();
		if (root == null)
			return res;
		Queue<Pair> q = new LinkedList<>();
		q.add(new Pair(root, 0));

		Map<Integer, Integer> map = new TreeMap<>();

		while (!q.isEmpty()) {
			Pair p = q.poll();
			TreeNode temp = p.node;
			int line = p.line;
			if (map.get(line) == null)
				map.put(line, temp.val);

			if (temp.left != null)
				q.add(new Pair(temp.left, line - 1));
			if (temp.right != null)
				q.add(new Pair(temp.right, line + 1));

		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			res.add(entry.getValue());
		}

		return res;
	}

	// -------------> Bottom View of Binary Tree <----------------
	public static ArrayList<Integer> bottomView(TreeNode root) {
		ArrayList<Integer> res = new ArrayList<>();
		if (root == null)
			return res;
		Queue<Pair> q = new LinkedList<>();
		q.add(new Pair(root, 0));
		Map<Integer, Integer> map = new TreeMap<>();

		while (!q.isEmpty()) {
			Pair p = q.poll();
			TreeNode temp = p.node;
			int line = p.line;
			map.put(line, temp.val);
			if (temp.left != null)
				q.add(new Pair(temp.left, line - 1));
			if (temp.right != null)
				q.add(new Pair(temp.right, line + 1));
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			res.add(entry.getValue());
		}

		return res;
	}

	// -------------> Right side View of Binary Tree <----------------
	public static List<Integer> rightSideView(TreeNode root) {
		List<Integer> res = new ArrayList<>();
		rightView(root, res, 0);
		return res;
	}

	public static void rightView(TreeNode node, List<Integer> res, int level) {
		if (node == null)
			return;
		if (level == res.size())
			res.add(node.val);
		rightView(node.right, res, level + 1);
		rightView(node.left, res, level + 1);
	}

	// -------------> Symmetric Tree (Means mirror image ) <----------------
	public static boolean isSymmetric(TreeNode root) {
		return (root == null) || isSymmetricView(root.left, root.right);
	}

	public static boolean isSymmetricView(TreeNode left, TreeNode right) {
		if (left == null || right == null)
			return left == right;
		if (left.val != right.val)
			return false;
		return isSymmetricView(left.left, right.right) && isSymmetricView(left.right, right.left);
	}

	// -------------> Invert Binary Tree ) <----------------
	public static TreeNode invertTree(TreeNode root) {
		if (root == null) {
			return root;
		}
		TreeNode temp = root.left;
		root.left = root.right;
		root.right = temp;
		invertTree(root.left);
		invertTree(root.right);
		return root;
	}

	// ------------->Serialize & Deserialize Binary Tree ) <----------------
	// Encodes a tree to a single string.
	public static String serialize(TreeNode root) {
		if (root == null)
			return "";
		Queue<TreeNode> q = new LinkedList<>();
		StringBuilder s = new StringBuilder();
		q.add(root);
		while (!q.isEmpty()) {
			TreeNode node = q.poll();
			if (node == null) {
				s.append("#,");
			} else {
				s.append(node.val).append(",");
				q.add(node.left);
				q.add(node.right);

			}
		}
		return s.toString();
	}

	// Decodes your encoded data to tree.
	public static TreeNode deserialize(String data) {
		if (data.isEmpty())
			return null;
		Queue<TreeNode> q = new LinkedList<>();
		String[] values = data.split(",");
		TreeNode root = new TreeNode(Integer.parseInt(values[0]));
		q.add(root);
		int i = 1;
		while (!q.isEmpty() && i < values.length) {
			TreeNode node = q.poll();
			if (!values[i].equals("#")) {
				TreeNode leftNode = new TreeNode(Integer.parseInt(values[i]));
				node.left = leftNode;
				q.add(leftNode);
			}
			i++;
			if (!values[i].equals("#")) {
				TreeNode rightNode = new TreeNode(Integer.parseInt(values[i]));
				node.right = rightNode;
				q.add(rightNode);
			}
			i++;
		}
		return root;
	}

	// -------------> Subtree of Another Tree <----------------

	public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
		if (subRoot == null) {
			return true;
		}
		if (root == null) {
			return false;
		}
		if (isSametree(root, subRoot)) {
			return true;
		}
		return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
	}

	public static boolean isSametree(TreeNode root, TreeNode subRoot) {
		if (root == null || subRoot == null) {
			return root == subRoot;
		}
		if (root.val != subRoot.val) {
			return false;
		}
		return isSametree(root.left, subRoot.left) && isSametree(root.right, subRoot.right);
	}

//    ------> Construct Binary Tree from Inorder and Postorder Traversal <--------

	public static TreeNode buildTree(int[] inorder, int[] postorder) {
		TreeNode root = new TreeNode(inorder[0]);
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < inorder.length; i++) {
			map.put(inorder[i], i);
		}
		return buildTreeHelper(inorder, 0, inorder.length - 1, postorder, 0, postorder.length - 1, map);
	}

	public static TreeNode buildTreeHelper(int[] inorder, int is, int ie, int[] postorder, int ps, int pe,
			HashMap<Integer, Integer> map) {
		if (is > ie || ps > pe)
			return null;
		TreeNode root = new TreeNode(postorder[pe]);
		int inorderRoot = map.get(postorder[pe]);
		int numleft = inorderRoot - is;

		root.left = buildTreeHelper(inorder, is, inorderRoot - 1, postorder, ps, ps + numleft - 1, map);
		root.right = buildTreeHelper(inorder, inorderRoot + 1, ie, postorder, ps + numleft, pe - 1, map);
		return root;

	}

	// ===================================================
	// --------------------> Printing the List <-----------------
	// ====================================================
	public static void printList(List<Integer> list) {
		System.out.print("[");
		for (int i = 0; i < list.size(); i++) {
			System.out.print(list.get(i));
			if (i != list.size() - 1)
				System.out.print(", ");
		}
		System.out.println("]");
	}

	public static void main(String[] args) {

		// Create a sample binary tree
		// 1
		// / \
		// 2 3
		// / \
		// 4 5
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);

		// Create a sample binary tree
		// -10
		// / \
		// 9 20
		// / \
		// 15 7
		TreeNode root2 = new TreeNode(-10);
		root2.left = new TreeNode(9);
		root2.right = new TreeNode(20);
		root2.right.left = new TreeNode(15);
		root2.right.right = new TreeNode(7);

		// Create a sample binary tree
		// 10
		// / \
		// 20 30
		// / \ / \
		// 40 60 90 100
		TreeNode root3 = new TreeNode(10);
		root3.left = new TreeNode(20);
		root3.right = new TreeNode(30);
		root3.left.left = new TreeNode(40);
		root3.left.right = new TreeNode(60);
		root3.right.left = new TreeNode(90);
		root3.right.right = new TreeNode(100);

		// -----------------------> PreOrder Traversal <--------------
//        System.out.println("PreOrder Traversal of Tree:");
//        List<Integer> result = preorderTraversal(root);
//        printList(result);

		// -----------------------> InOrder Traversal <--------------
//        System.out.println("InOrder Traversal of Tree:");
//        List<Integer> result = inorderTraversal(root);
//        printList(result);

		// -----------------------> Post Order Traversal <--------------
//        System.out.println("Post Traversal of Tree:");
//        List<Integer> result = postorderTraversal(root);
//        printList(result);

		// -----------------------> Level Order Traversal <--------------
//        List<List<Integer>> result = levelOrder(root);
//        System.out.println("Level Order Traversal of Tree:");
//        for (List<Integer> level : result) {
//            System.out.print(level + ", ");
//        }

		// -----------------------> Height of binary Tree <--------------
//        System.out.println("height of Binary tree -> " + maxDepth(root));

		// ----------------------->Check if the Binary Tree is Balanced Binary Tree
		// <--------------
//        System.out.println("Result  -> " + isBalanced(root));

		// -----------------------> Diameter of binary Tree <--------------
//        System.out.println("Diamter  of Binary tree -> " + diameterOfBinaryTree(root));

		// -----------------------> Same Tree or not <--------------
//        System.out.println(" Same Tree or not -> " + isSameTree(root, root));

		// -----------------------> Maximum Path Sum <--------------
//        System.out.println(" Maximum Path Sum -> " + maxPathSum(root2));

		// -----------------------> Maximum Path Sum <--------------
//        List<List<Integer>> ans = zigzagLevelOrder(root);
//        System.out.println(ans);

		// -----------------------> Boundary Traversal <--------------
//        System.out.println("Post Traversal of Tree:");
//        List<Integer> result = printBoundary(root);
//        printList(result);

		// -----------------------> Top View <--------------
//        System.out.println("Top view");
//        ArrayList<Integer> result = topView(root3);
//        for (int i : result) {
//            System.out.print(i + " ");
//        }

		// -----------------------> bottom View <--------------
//        System.out.println("\n" + "Bottom view");
//        ArrayList<Integer> result1 = bottomView(root3);
//        for (int i : result1) {
//            System.out.print(i + " ");
//        }

		// -----------------------> Right Side View <--------------
//        System.out.println("\n" + "Right side view");
//        List<Integer> result = rightSideView(root);
//        for (int i : result) {
//            System.out.print(i + " ");
//        }

		// -----------------------> Symmetric tree or not <--------------
//		System.out.println("Tree is Symmetric or not -> " + isSymmetric(root));

		// -----------------------> Invert Binary Tree <--------------
		TreeNode node = invertTree(root3);
//		System.out.println(" Invert Binary Tree --> " + node);

		// ------------->Serialize & Deserialize Binary Tree ) <----------------
		// Print original tree using in-order traversal
//        System.out.print("Orignal Tree: ");
//        inorderTraversal(root);
//        System.out.println();
//
//        // Serialize the tree into a string
//        String serialized = serialize(root);
//        System.out.println("Serialized: " + serialized);
//
//        // Deserialize the string back into a tree
//        TreeNode deserialized = deserialize(serialized);
//
//        // Print tree after deserialization
//        System.out.print("Tree after deserialisation: ");
//        inorderTraversal(deserialized);

		// -------------> Subtree of Another Tree <----------------

	}
}
