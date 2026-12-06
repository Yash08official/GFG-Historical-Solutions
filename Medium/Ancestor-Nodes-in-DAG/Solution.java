
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            result.add(new ArrayList<>());
        }

        for (int u = 0; u < V; u++) {

            boolean[] visited = new boolean[V];

            dfs(u, adj, visited);

            for (int v = 0; v < V; v++) {

                // Exclude the starting vertex itself
                if (v != u && visited[v]) {
                    result.get(v).add(u);
                }
            }
        }

        return result;
    }

    private void dfs(int node,
                     ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}
