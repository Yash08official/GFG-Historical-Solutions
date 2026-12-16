
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        int odd = 0;

        // Count vertices with odd degree
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        // More than two odd-degree vertices
        if (odd > 2) {
            return 0;
        }

        // Find a vertex having at least one edge
        int start = -1;

        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty()) {
                start = i;
                break;
            }
        }

        // No edges: Euler circuit (empty circuit)
        if (start == -1) {
            return 2;
        }

        // Check connectivity using DFS
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }

        // Every non-isolated vertex must be visited
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        // Determine Euler circuit or path
        if (odd == 0) {
            return 2;
        }

        if (odd == 2) {
            return 1;
        }

        return 0;
    }
}
