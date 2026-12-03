
class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int V = adj.size();
        int[] color = new int[V];

        return solve(0, V, m, adj, color);
    }

    private boolean solve(int node, int V, int m,
                          ArrayList<ArrayList<Integer>> adj,
                          int[] color) {

        // All vertices have been colored
        if (node == V) {
            return true;
        }

        // Try every available color
        for (int c = 1; c <= m; c++) {

            boolean safe = true;

            // Check all adjacent vertices
            for (int neighbor : adj.get(node)) {

                if (color[neighbor] == c) {
                    safe = false;
                    break;
                }
            }

            if (safe) {

                // Assign the color
                color[node] = c;

                // Color the next vertex
                if (solve(node + 1, V, m, adj, color)) {
                    return true;
                }

                // Backtrack: remove the assigned color
                color[node] = 0;
            }
        }

        return false;
    }
}
