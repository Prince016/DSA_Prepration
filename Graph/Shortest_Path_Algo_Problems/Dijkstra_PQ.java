package Graph.Shortest_Path_Algo_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra_PQ {

    public int[] dijkstra(int V, int[][] edges, int src) {
        // code here
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[]{v, wt});
//            adj.get(v).add(new int[]{u, wt});
        }
//        PriorityQueue<int[]> pq = new PriorityQueue<>()
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int[] dis = new int[V];
        Arrays.fill(dis, (int) 1e9);
        dis[src] = 0;
        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int edgeDis = curr[0];
            int node = curr[1];
            if (edgeDis > dis[node]) continue;

            for (int[] edge : adj.get(node)) {
                int adjNode = edge[0];
                int wt = edge[1];
                if (edgeDis + wt < dis[adjNode]) {
                    dis[adjNode] = edgeDis + wt;
                    pq.offer(new int[]{dis[adjNode], adjNode});
                }
            }
        }
        return dis;
    }

    public static void main(String[] args) {
        Dijkstra_PQ obj = new Dijkstra_PQ();

        int V = 3, S = 2;
        int[][] edges = {
                {0, 1, 1}, {0, 2, 6}, {1, 2, 3}, {1, 0, 1}, {2, 1, 3}, {2, 0, 6}
//                {0, 1, 1}, {0, 2, 6}, {1, 2, 3}, {2, 1, 3}
        };

        int[] res = obj.dijkstra(V, edges, S);

        for (int val : res) {
            System.out.print(val + " ");
        }
    }
}
