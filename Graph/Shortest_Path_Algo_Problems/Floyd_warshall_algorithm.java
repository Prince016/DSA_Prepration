package Graph.Shortest_Path_Algo_Problems;

public class Floyd_warshall_algorithm {

    public void floydWarshall(int[][] dist) {
        int n = dist.length;
        int INF = (int) 1e9;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][j] == -1)
                    dist[i][j] = INF;
                if (i == j)
                    dist[i][j] = 0;
            }
        }

        for (int via = 0; via < n; via++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][via] == INF || dist[via][j] == INF) continue;

                    dist[i][j] = Math.min(dist[i][j], (dist[i][via] + dist[via][j]));
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][j] == INF)
                    dist[i][j] = -1;
            }
        }
    }


//    another soluti0n if negative edge is also countable

    public void floydWarshall1(int[][] dist) {
        int n = dist.length;
        int INF = 100000000;

        for (int via = 0; via < n; via++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (dist[i][via] == INF || dist[via][j] == INF) continue;

                    dist[i][j] = Math.min(
                            dist[i][j],
                            dist[i][via] + dist[via][j]
                    );
                }
            }

        }
    }

    public static void main(String[] args) {
        Floyd_warshall_algorithm obj = new Floyd_warshall_algorithm();

        int[][] dist = {{0, 2, -1, -1}, {1, 0, 3, -1}, {-1, -1, 0, -1}, {3, 5, 4, 0}};

        // Create instance of Solution class

        // Find shortest distances
        obj.floydWarshall(dist);

        // Output the shortest distance dist
        int n = dist.length;
        System.out.println("The shortest distance dist is:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }

    }
}
