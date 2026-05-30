package Graph.Shortest_Path_Algo_Problems;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Shortest_Path_in_Undirected_Graph_with_Weights {

    public int[] shortestPath(int[][] edges, int N, int M, int src) {

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < edges.length; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        int[] dist = new int[N];
        for (int i = 0; i < N; i++) dist[i] = (int) 1e9;
        dist[src] = 0;
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neigbour : adj.get(node)) {
                if (dist[node] + 1 < dist[neigbour]) {
                    dist[neigbour] = 1 + dist[node];
                    q.add(neigbour);
                }
            }
        }

        for (int i = 0; i < N; i++) {
            if (dist[i] == (int) 1e9) {
                dist[i] = -1;
            }
        }
        return dist;

    }

    public static void main(String[] args) {
        Shortest_Path_in_Undirected_Graph_with_Weights obj = new Shortest_Path_in_Undirected_Graph_with_Weights();

        int N = 9, M = 10;
        int[][] edges = {
                {0, 1}, {0, 3}, {3, 4}, {4, 5}, {5, 6},
                {1, 2}, {2, 6}, {6, 7}, {7, 8}, {6, 8}
        };

        int[] result = obj.shortestPath(edges, N, M, 0);

        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}
