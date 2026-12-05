
import java.util.*;

class Solution {

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: DFS on the original graph
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, stack);
            }
        }

        // Step 2: Create the reversed graph
        ArrayList<ArrayList<Integer>> reverse =
            new ArrayList<>();

        for (int i = 0; i < V; i++) {
            reverse.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                reverse.get(neighbor).add(i);
            }
        }

        // Step 3: DFS on the reversed graph
        Arrays.fill(visited, false);

        int count = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                count++;
                dfsReverse(node, reverse, visited);
            }
        }

        return count;
    }

    // First DFS: store vertices by finishing time
    private void dfs(int node,
                     ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited,
                     Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited, stack);
            }
        }

        stack.push(node);
    }

    // Second DFS: explore the reversed graph
    private void dfsReverse(int node,
                            ArrayList<ArrayList<Integer>> reverse,
                            boolean[] visited) {

        visited[node] = true;

        for (int neighbor : reverse.get(node)) {
            if (!visited[neighbor]) {
                dfsReverse(neighbor, reverse, visited);
            }
        }
    }
}
