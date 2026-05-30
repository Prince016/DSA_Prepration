package Graph.Topo_Sort_Problems;

import java.util.ArrayList;
import java.util.Stack;

public class Topo_Sort {

    public void dfs(int node, int v, ArrayList<ArrayList<Integer>> list, Stack<Integer> st, int[] vis) {

        vis[node] = 1;

        for (int aj : list.get(node)) {
            if (vis[aj] == 0) {
                vis[aj] = 1;
                dfs(aj, v, list, st, vis);
            }
        }

        st.push(node);
    }

    public ArrayList<Integer> topoSort(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            list.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            list.get(u).add(v);
        }
        Stack<Integer> stack = new Stack<>();
        int[] vis = new int[V];

        for (int i = 0; i < V; i++) {
            if (vis[i] == 0) {
                dfs(i, V, list, stack, vis);
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        return result;
    }


    public static void main(String[] args) {
        Topo_Sort obj = new Topo_Sort();
        int V = 6;

        int[][] edges = {{1, 3}, {2, 3}, {4, 1}, {4, 0}, {5, 0}, {5, 2}};

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Adding edges
        adj.get(5).add(0);
        adj.get(5).add(2);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);

        // Create object of Solution class

        // Get the topological order
        ArrayList<Integer> res = obj.topoSort(V, edges);

        // Print result
        System.out.print("Topological Sort: ");
        for (int node : res) {
            System.out.print(node + " ");
        }
    }
}
