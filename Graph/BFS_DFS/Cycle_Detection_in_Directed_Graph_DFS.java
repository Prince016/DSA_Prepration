package Graph.BFS_DFS;

import java.util.ArrayList;
import java.util.List;

public class Cycle_Detection_in_Directed_Graph_DFS {

	public boolean dfs(int v, int[][] edges, int[] vis, int[] path, int node) {
		vis[node] = 1;
		path[node] = 1;

		for (int j = 0; j < v; j++) {
			if (edges[j][0] == node) {
				int neighbor_node = edges[j][1];
				if (vis[neighbor_node] == 0) {
					if (dfs(v, edges, vis, path, neighbor_node))
						return true;
				} else if (path[neighbor_node] == 1)
					return true;
			}
		}

		path[node] = 0;
		return false;
	}

	public boolean isCyclic(int v, int[][] edges) {
		int[] vis = new int[v];
		int[] path = new int[v];

		for (int i = 0; i < v; i++) {
			if (vis[i] == 0) {
				if (dfs(v, edges, vis, path, i))
					return true;
			}
		}
		return false;
	}

//    ------------------------------------------------------------------
//    using the list not by matrix
//    ----------------------------------------------------
	public boolean canFinish(int numCourses, int[][] prerequisites) {
		List<List<Integer>> adj = new ArrayList<>();
		for (int i = 0; i < numCourses; i++)
			adj.add(new ArrayList<>());

		for (int[] pre : prerequisites)
			adj.get(pre[1]).add(pre[0]);

		boolean[] vis = new boolean[numCourses];
		boolean[] path = new boolean[numCourses];

		for (int i = 0; i < numCourses; i++)
			if (!vis[i] && dfs(i, adj, vis, path))
				return false;

		return true;
	}

	private boolean dfs(int node, List<List<Integer>> adj, boolean[] vis, boolean[] path) {
		vis[node] = path[node] = true;

		for (int next : adj.get(node))
			if (!vis[next] && dfs(next, adj, vis, path))
				return true;
			else if (path[next])
				return true;

		path[node] = false;
		return false;
	}

	public static void main(String[] args) {

		Cycle_Detection_in_Directed_Graph_DFS obj = new Cycle_Detection_in_Directed_Graph_DFS();
		int v = 4;
		int[][] edges = { { 0, 1 }, { 1, 2 }, { 2, 0 }, { 2, 3 } };

		System.out.println("Result -> " + obj.isCyclic(v, edges));
	}
}
