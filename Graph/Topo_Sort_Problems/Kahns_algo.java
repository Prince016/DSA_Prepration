package Graph.Topo_Sort_Problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Kahns_algo {


    public int[] topologicalSort(int V, ArrayList<ArrayList<Integer>> adj) {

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

		int[] topo = new int[V];
		int j = 0;
        while (!q.isEmpty()) {
            int val = q.peek();
            q.poll();
            topo[j++] = val;

            for (int vertex : adj.get(val)) {
                indegree[vertex]--;
                if (indegree[vertex] == 0)
                    q.add(vertex);
            }
        }
        return topo;
    }

    public static void main(String[] args) {
        Kahns_algo obj = new Kahns_algo();
        int V = 6;

        // Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Adding edges
        adj.get(5).add(0);
        adj.get(5).add(2);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);


        // Call the function to get topological sort
        int[] ans = obj.topologicalSort(V, adj);

        // Print the result
        for (int val : ans) {
            System.out.print(val + " ");
        }


// ---------------------------> if the nodes are random then what we do help me in this

        int[] nodes = {10, 20, 30, 50};

        // Step 1: Mapping
        HashMap<Integer, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> reverseMap = new HashMap<>();

        int index = 0;
        for (int node : nodes) {
            map.put(node, index);
            reverseMap.put(index, node);
            index++;
        }

        int Vet = nodes.length;

        // Step 2: Build graph
        ArrayList<ArrayList<Integer>> adj1 = new ArrayList<>();
        for (int i = 0; i < Vet; i++) adj1.add(new ArrayList<>());

        // Edges
        adj1.get(map.get(10)).add(map.get(20));
        adj1.get(map.get(20)).add(map.get(30));
        adj1.get(map.get(50)).add(map.get(30));

        // Step 3: Run Kahn's
        Kahns_algo obj1 = new Kahns_algo();
        int[] topo = obj1.topologicalSort(V, adj1);

        // Step 4: Convert back
        for (int i : topo) {
            System.out.print(reverseMap.get(i) + " ");
        }


    }
}
