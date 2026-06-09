package Graph.MST_Disjoint_Set_Problems;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Prims_Algo {


    static class Pair {
        int node;
        int wt;

        Pair(int node, int wt) {
            this.node = node;
            this.wt = wt;
        }
    }

    //    it is calculating the min distance only if you want the path also then you have to do some modification also
    public int spanningTree(int V, int[][] edges) {

        List<List<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt));
        }

        PriorityQueue<Pair> p = new PriorityQueue<>((a, b) -> a.wt - b.wt);
        boolean[] vis = new boolean[V];
        p.offer(new Pair(0, 0));
        int sum = 0;

        while (!p.isEmpty()) {
            Pair curr = p.poll();
            int node = curr.node;
            int dist = curr.wt;

            if (vis[node]) {
                continue;
            }
            vis[node] = true;
            sum += dist;

            for (Pair neighbour : adj.get(node)) {
                if (!vis[neighbour.node]) {
                    p.offer(new Pair(neighbour.node, neighbour.wt));
                }
            }

        }
        return sum;
    }

//------------------------------------------------------------------------------------------------
//    to caculate the mst in this

    static class Pair1 {
        int node;
        int weight;
        int parent;

        Pair1(int weight, int node, int parent) {
            this.weight = weight;
            this.node = node;
            this.parent = parent;
        }
    }

    public int spanningTree1(int V, int[][] edges) {

        List<List<Pair1>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new Pair1(wt, v, -1));
            adj.get(v).add(new Pair1(wt, u, -1));
        }

        PriorityQueue<Pair1> pq = new PriorityQueue<>((a, b) -> a.weight - b.weight);
        boolean[] vis = new boolean[V];
        List<int[]> mstEdges = new ArrayList<>();
        pq.offer(new Pair1(0, 0, -1));
        int sum = 0;

        while (!pq.isEmpty()) {
            Pair1 curr = pq.poll();
            int node = curr.node;
            int wt = curr.weight;
            int parent = curr.parent;

            if (vis[node]) {
                continue;
            }

            vis[node] = true;
            sum += wt;

            if (parent != -1) {
                mstEdges.add(new int[]{parent, node, wt});
            }

            for (Pair1 nbr : adj.get(node)) {
                if (!vis[nbr.node]) {
                    pq.offer(new Pair1(nbr.weight, nbr.node, node));
                }
            }
        }

        System.out.println("MST Edges:");
        for (int[] edge : mstEdges) {
            System.out.println(edge[0] + " -> " + edge[1] + " weight = " + edge[2]);
        }

        return sum;
    }


    public static void main(String[] args) {
        Prims_Algo obj = new Prims_Algo();
        int v = 5;
        int[][] edges = {{0, 1, 2}, {0, 2, 1}, {1, 2, 1}, {2, 3, 2}, {3, 4, 1}, {4, 2, 2}};

        int result = obj.spanningTree1(v, edges);

        System.out.println("Result ->" + result);
    }
}
