package Graph.BFS_DFS;

public class Cycle_Detection_in_Directed_Graph_DFS {


    public boolean dfs(int v, int[][] edges, int[] vis, int[] path, int i) {
        vis[i] = 1;
        path[i] = 1;

        for (int j = 0; j < v; j++) {
            if (edges[j][0] == i) {
                int nei = edges[j][1];
                if (vis[nei] == 0) {
                    if (dfs(v, edges, vis, path, nei)) return true;
                } else if (path[nei] == 1) return true;
            }
        }

        path[i] = 0;
        return false;
    }

    public boolean isCyclic(int v, int[][] edges) {
        int[] vis = new int[v];
        int[] path = new int[v];

        for (int i = 0; i < v; i++) {
            if (vis[i] == 0) {
                if (dfs(v, edges, vis, path, i)) return true;
            }
        }
        return false;
    }


    public static void main(String[] args) {

        Cycle_Detection_in_Directed_Graph_DFS obj = new Cycle_Detection_in_Directed_Graph_DFS();
        int v = 4;
        int[][] edges = {{0, 1}, {1, 2}, {2, 0}, {2, 3}};

        System.out.println("Result -> " + obj.isCyclic(v, edges));
    }
}
