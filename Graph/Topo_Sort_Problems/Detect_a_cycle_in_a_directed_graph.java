package Graph.Topo_Sort_Problems;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Detect_a_cycle_in_a_directed_graph {

    public boolean hasCycle(int V, List<List<Integer>> adj) {

        int[] indegree = new int[V];
        for (int i = 0; i < V; i++) {
            for (int val : adj.get(i)) {
                indegree[val]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;
        int j = 0;
        while (!q.isEmpty()) {
            int val = q.peek();
            q.poll();
            count++;

            for (int vertex : adj.get(val)) {
                indegree[vertex]--;
                if (indegree[vertex] == 0) q.add(vertex);
            }
        }

        if (count == V) return false;
        return true;

    }


    public static void main(String[] args) {
        Detect_a_cycle_in_a_directed_graph obj = new Detect_a_cycle_in_a_directed_graph();

        int V = 4;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(3).add(1);

        if (obj.hasCycle(V, adj))
            System.out.println("Cycle detected");
        else
            System.out.println("No cycle");

    }
}
