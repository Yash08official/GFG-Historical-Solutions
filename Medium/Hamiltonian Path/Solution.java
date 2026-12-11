
class Solution {

    public boolean checkPath(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        // Try every vertex as a starting point
        for (int start = 0; start < V; start++) {

            if (dfs(adj, visited, start, 1, V)) {
                return true;
            }

            // Reset visited before trying another starting vertex
            Arrays.fill(visited, false);
        }

        return false;
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> adj,
                        boolean[] visited,
                        int curr,
                        int count,
                        int V) {

        // All vertices have been visited
        if (count == V) {
            return true;
        }

        // Mark current vertex
        visited[curr] = true;

        // Explore adjacent vertices
        for (int neighbor : adj.get(curr)) {

            if (!visited[neighbor]) {

                if (dfs(adj, visited, neighbor, count + 1, V)) {
                    return true;
                }
            }
        }

        // Backtracking
        visited[curr] = false;

        return false;
    }
}
