import java.util.*;

class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int MOD = 1000000007;

        int[] indegree = new int[n];

        // Calculate indegree of every vertex
        for (int i = 0; i < n; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Topological sorting using Kahn's algorithm
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // dp[i] = number of paths from u to vertex i
        long[] dp = new long[n];
        dp[u] = 1;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {

                // Add paths reaching node to paths reaching neighbor
                dp[neighbor] = (dp[neighbor] + dp[node]) % MOD;

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return (int) dp[v];
    }
}
