package Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DFS {

    public void dfs(int V, ArrayList<ArrayList<Integer>> adj, boolean[] vis, ArrayList<Integer> dfsList) {

        vis[V] = true;
        dfsList.add(V);

        for (Integer it : adj.get(V)) {
            if (!vis[it]) {
                vis[it] = true;
                dfs(it, adj, vis, dfsList);
            }
        }
    }
// ------------   using Matrix -------------------
    public void dfs2 (int node, boolean[] visited, int[][] isConnected, int n){
         visited[node]=true;

         for(int i=0;i<n;i++){
             if(isConnected[node][i]==1 && !visited[i]){
                 dfs2(i,visited,isConnected,n);
             }
         }
    }

    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] vis = new boolean[V+1];
        vis[0] = true;
        ArrayList<Integer> list = new ArrayList<>();
        dfs(0, adj, vis, list);

        return list;
    }


    public static void main(String[] args) {
        // Number of vertices
        int V = 5;

        // Adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(0).add(4);
        adj.get(4).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(1).add(3);
        adj.get(3).add(1);


        // Create object
        DFS sol = new DFS();

        // Run DFS from node 0
        ArrayList<Integer> result = sol.dfsOfGraph(V, adj);

        // Print traversal
        for (int x : result) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}

