package Graph.Shortest_Path_Algo_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class Shortest_Path_in_DAG {

    private void topoSort(int node, List<List<int[]>> adj, int[] visited, Stack<Integer> stack) {

        visited[node] = 1;
        for (int[] neig : adj.get(node)) {
            if (visited[neig[0]] == 0) {
                visited[neig[0]] = 1;
                topoSort(neig[0], adj, visited, stack);
            }
        }

        stack.push(node);
    }


    public int[] shortestPath(int N, int M, int[][] edges) {

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < M; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            adj.get(u).add(new int[]{v, wt});
        }
        int[] vis = new int[N];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < N; i++) {
            if (vis[i] == 0) {
                topoSort(i, adj, vis, st);
            }
        }

        int[] dis = new int[N];
        Arrays.fill(dis, (int) 1e9);
        dis[0] = 0;
        while (!st.isEmpty()) {
            int node = st.pop();

            if (dis[node] != (int) 1e9) {

                for (int[] neigbour : adj.get(node)) {
                    int v = neigbour[0];
                    int wt = neigbour[1];

                    if (dis[node] + wt < dis[v]) {
                        dis[v] = dis[node] + wt;
                    }
                }
            }
        }

        for(int i=0;i<N;i++){
            if(dis[i]==(int)1e9){
                dis[i]=-1;
            }
        }

        return dis;
    }


    public static void main(String[] args) {
        Shortest_Path_in_DAG obj = new Shortest_Path_in_DAG();

        int N = 6, M = 7;

        // Edge list with weights
        int[][] edges = {
                {0, 1, 2}, {0, 4, 1}, {4, 5, 4},
                {4, 2, 2}, {1, 2, 3}, {2, 3, 6}, {5, 3, 1}
        };

        // Create object of Solution class

        // Get shortest path from source (0)
        int[] result = obj.shortestPath(N, M, edges);

        // Print the shortest distances
        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}
