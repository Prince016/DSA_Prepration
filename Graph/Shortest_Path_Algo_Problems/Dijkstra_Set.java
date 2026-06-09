package Graph.Shortest_Path_Algo_Problems;

import java.util.*;

public class Dijkstra_Set {

    static class Pair {
        int dist;
        int node;

        Pair(int dist, int node) {
            this.dist = dist;
            this.node = node;
        }
    }

    public int[] dijkstra(int V, int[][] edges, int src) {

        List<List<int[]>> adj = new ArrayList<>();
        int max = Integer.MAX_VALUE;

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[]{v, wt});

            // adj.get(v).add(new int[]{u, wt});
        }

        TreeSet<Pair> set = new TreeSet<>((a, b) -> {
            if (a.dist == b.dist) {
                return a.node - b.node;
            }
            return a.dist - b.dist;
        });

        int[] dis = new int[V];
        Arrays.fill(dis, (int) 1e9);

        dis[src] = 0;

        set.add(new Pair(0, src));

        while (!set.isEmpty()) {

            Pair curr = set.pollFirst();

            int edgeDis = curr.dist;
            int node = curr.node;

            for (int[] edge : adj.get(node)) {

                int adjNode = edge[0];
                int wt = edge[1];

                if (edgeDis + wt < dis[adjNode]) {

//                    if (dis[adjNode] != (int) 1e9) {
                        set.remove(new Pair(dis[adjNode], adjNode));
//                    }

                    dis[adjNode] = edgeDis + wt;

                    set.add(new Pair(dis[adjNode], adjNode));
                }
            }
        }

        return dis;
    }

    public static void main(String[] args) {

        Dijkstra_Set obj = new Dijkstra_Set();

        int V = 3, S = 2;

        int[][] edges = {
                {0, 1, 1},
                {0, 2, 6},
                {1, 2, 3},
                {1, 0, 1},
                {2, 1, 3},
                {2, 0, 6}
        };

        int[] res = obj.dijkstra(V, edges, S);

        for (int val : res) {
            System.out.print(val + " ");
        }
    }
}