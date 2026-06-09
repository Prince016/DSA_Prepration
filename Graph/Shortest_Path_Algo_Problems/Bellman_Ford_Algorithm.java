package Graph.Shortest_Path_Algo_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bellman_Ford_Algorithm {

    public int[] bellmanFord(int V, int[][] edges, int src) {
        int[] dis = new int[V];
        int INF = (int)1e8;
        Arrays.fill(dis, INF);
        dis[src] = 0;

        for (int i = 0; i < V - 1; i++) {
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (dis[u] != INF && dis[u] + wt < dis[v]) {
                    dis[v] = dis[u] + wt;
                }
            }
        }

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (dis[u] != INF && dis[u] + wt < dis[v]) {
                    return  new int[]{-1};
                }
            }

        return dis;
    }

    public static void main(String[] args) {
        Bellman_Ford_Algorithm obj = new Bellman_Ford_Algorithm();

        int v = 6, src = 0;
        int[][] edges = {
                {3, 2, 6},
                {5, 3, 1},
                {0, 1, 5},
                {1, 5, -3},
                {1, 2, -2},
                {3, 4, -2},
                {2, 4, 3}
        };
        int[] result = obj.bellmanFord(v, edges, src);

        for (int val : result) {
            System.out.print(val + " ");
        }

    }
}
