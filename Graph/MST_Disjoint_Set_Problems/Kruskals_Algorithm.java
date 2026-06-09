package Graph.MST_Disjoint_Set_Problems;

import java.util.Arrays;
import java.util.Comparator;

public class Kruskals_Algorithm {


    public int kruskalsMST(int V, int[][] edges) {
        Arrays.sort(edges, (a, b) -> a[2] - b[2]);
        Disjoint_Set ds = new Disjoint_Set(V);
        int wt = 0;
        int count = 0;

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            if (ds.findUPar(u) != ds.findUPar(v)) {
                ds.unionByRank(u, v);
                wt += w;
                count++;
//         ------------->       only for the output look better
//                System.out.println(u + " -> " + v + " weight = " + w);
                if (count == V - 1) break;
            }
        }

        return wt;
    }

    public static void main(String[] args) {
        Kruskals_Algorithm obj = new Kruskals_Algorithm();

        int[][] edges = {
                {0, 1, 10}, {1, 3, 15}, {2, 3, 4}, {2, 0, 6}, {0, 3, 5}
        };


        System.out.println(obj.kruskalsMST(4, edges));

    }
}
