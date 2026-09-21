package Graph.Medium;

import java.util.*;

public class CloneGraph {

	class Node {
		public int val;
		public List<Node> neighbors;

		public Node() {
			val = 0;
			neighbors = new ArrayList<Node>();
		}

		public Node(int _val) {
			val = _val;
			neighbors = new ArrayList<Node>();
		}

		public Node(int _val, ArrayList<Node> _neighbors) {
			val = _val;
			neighbors = _neighbors;
		}
	}

	Map<Node, Node> map = new HashMap<>();

//    By using the recursion --------------------------------------------------------------
	public Node cloneGraph(Node node) {
		if (node == null) {
			return null;
		}
		if (map.containsKey(node)) {
			return map.get(node);
		}
		Node clone = new Node(node.val);
		map.put(node, clone);
		for (Node neighbor : node.neighbors) {
			clone.neighbors.add(cloneGraph(neighbor));
		}
		return clone;
	}

//---> by using the DFS <--------------------------------

	public Node dfs(Node node, Map<Node, Node> map) {
		if (map.containsKey(node)) {
			return map.get(node);
		}
		Node copy = new Node(node.val);
		map.put(node, copy);
		for (Node neighbor : node.neighbors) {
			copy.neighbors.add(dfs(neighbor, map));
		}
		return copy;
	}

	public Node cloneGraph2(Node node) {
		if (node == null)
			return null;
		Map<Node, Node> map = new HashMap<>();
		return dfs(node, map);
	}

	public static void main(String[] args) {

	}
}
