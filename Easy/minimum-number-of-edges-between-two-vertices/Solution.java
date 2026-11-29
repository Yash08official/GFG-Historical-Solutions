class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int n = adj.size();

        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new LinkedList<>();

        queue.add(u);
        dist[u] = 0;

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == v) {
                return dist[current];
            }

            for (int neighbor : adj.get(current)) {

                if (dist[neighbor] == -1) {

                    dist[neighbor] = dist[current] + 1;

                    queue.add(neighbor);
                }
            }
        }

        return -1;
    }
}
