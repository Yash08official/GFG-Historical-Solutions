
class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();

        boolean[] visited = new boolean[V];
        int[] level = new int[V];

        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        visited[0] = true;
        level[0] = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            if (node == x) {
                return level[node];
            }

            for (int neighbour : adj.get(node)) {
                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    level[neighbour] = level[node] + 1;
                    queue.add(neighbour);
                }
            }
        }

        return -1;
    }
}
