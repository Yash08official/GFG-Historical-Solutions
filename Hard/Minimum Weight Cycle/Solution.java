
import java.util.*;

class Solution {

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();
        final int INF = 1000000000;

        int[][] dist = new int[V][V];
        int[][] weight = new int[V][V];

        // Initialize matrices
        for (int i = 0; i < V; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(weight[i], INF);

            dist[i][i] = 0;
        }

        // Build adjacency matrices
        for (int u = 0; u < V; u++) {

            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                weight[u][v] = Math.min(weight[u][v], w);
                dist[u][v] = Math.min(dist[u][v], w);
            }
        }

        long answer = Long.MAX_VALUE;

        // Floyd-Warshall with cycle detection
        for (int k = 0; k < V; k++) {

            // Check cycles containing vertex k
            for (int i = 0; i < k; i++) {
                for (int j = 0; j < i; j++) {

                    if (dist[i][j] != INF &&
                        weight[i][k] != INF &&
                        weight[k][j] != INF) {

                        long cycle = (long) dist[i][j]
                                   + weight[i][k]
                                   + weight[k][j];

                        answer = Math.min(answer, cycle);
                    }
                }
            }

            // Floyd-Warshall update
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF) {

                        dist[i][j] = Math.min(
                            dist[i][j],
                            dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }

        return answer == Long.MAX_VALUE ? -1 : (int) answer;
    }
}
