package Graph.Medium;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Course_Schedule {

//    ---------------------------------------- now using dfs  -------------------------------------

	public boolean canFinish(int numCourses, int[][] prerequisites) {
		List<List<Integer>> adj = new ArrayList<>();

		for (int i = 0; i < numCourses; i++) {
			adj.add(new ArrayList<>());
		}

		for (int[] pre : prerequisites) {
			adj.get(pre[1]).add(pre[0]);
		}
		boolean vis[] = new boolean[numCourses];
		boolean path[] = new boolean[numCourses];

		for (int i = 0; i < numCourses; i++) {
			if (!vis[i] && dfs(i, adj, vis, path))
				return false;
		}

		return true;

	}

	public boolean dfs(int node, List<List<Integer>> adj, boolean vis[], boolean path[]) {
		vis[node] = true;
		path[node] = true;

		for (int next : adj.get(node)) {
			if (!vis[next] && dfs(next, adj, vis, path))
				return true;
			else if (path[next]) {
				return true;
			}
		}
		path[node] = false;
		return false;
	}

//    ---------------------------------------- now using bfs and kahns algo -------------------------------------
	public boolean canFinish_BFS(int numCourses, int[][] prerequisites) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int i = 0; i < numCourses; i++) {
			adj.add(new ArrayList<>());
		}

		for (int i = 0; i < prerequisites.length; i++) {
			adj.get(prerequisites[i][0]).add(prerequisites[i][1]);
		}

		int[] indegree = new int[numCourses];
		for (int i = 0; i < numCourses; i++) {
			for (int it : adj.get(i)) {
				indegree[it]++;
			}
		}

		Queue<Integer> q = new LinkedList<>();
		for (int i = 0; i < numCourses; i++) {
			if (indegree[i] == 0) {
				q.add(i);
			}
		}

		List<Integer> topo = new ArrayList<>();
		while (!q.isEmpty()) {
			int node = q.peek();
			q.remove();
			topo.add(node);
			for (int it : adj.get(node)) {
				indegree[it]--;
				if (indegree[it] == 0) {
					q.add(it);
				}
			}
		}

		if (topo.size() == numCourses)
			return true;
		return false;
	}

	public static void main(String[] args) {
		Course_Schedule obj = new Course_Schedule();

		int numCourses = 2;
		int[][] prerequisites = { { 1, 0 }, { 0, 1 } };
		System.out.println(obj.canFinish(numCourses, prerequisites));
		System.out.println(obj.canFinish_BFS(numCourses, prerequisites));
	}
}
