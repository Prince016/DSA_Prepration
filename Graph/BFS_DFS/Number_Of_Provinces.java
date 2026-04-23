package Graph.BFS_DFS;

import java.util.ArrayList;

public class Number_Of_Provinces {

    //    --------> By using the Array List
    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;
        ArrayList<ArrayList<Integer>> adlist = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adlist.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    adlist.get(i).add(j);
                    adlist.get(j).add(i);
                }
            }
        }

        int count = 0;
        int[] vis = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                count++;
                dfs(i, adlist, vis);
            }
        }

        return count;
    }

    public void dfs(int node, ArrayList<ArrayList<Integer>> adlist, int[] vis) {
        vis[node] = 1;
        for (Integer it : adlist.get(node)) {
            if (vis[it] == 0) {
                dfs(it, adlist, vis);
            }
        }
    }

    //    --------> By using the Matrix
    public int findCircleNum2(int[][] isConnected) {
        int n = isConnected.length;
        int count = 0;
        int[] vis = new int[n];

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                count++;
                dfs2(i, isConnected, vis, n);
            }
        }

        return count;
    }

    public void dfs2(int node, int[][] isConnected, int[] vis, int n) {
        vis[node] = 1;
        for (int i = 0; i < n; i++) {
            if (isConnected[node][i] == 1 && vis[i] == 0) {
                dfs2(i, isConnected, vis, n);
            }
        }
    }

    public static void main(String[] args) {
// Input adjacency matrix
//        int[][] adj = {
//                {1, 0, 1},
//                {0, 1, 0},
//                {1, 0, 1}
//        };

        int[][] adj = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };

        // Number of vertices
        int V = 3;

        // Create object of Solution class
        Number_Of_Provinces sol = new Number_Of_Provinces();

        // Call function and print result
        System.out.println(sol.findCircleNum(adj));
    }
}
