
class Solution {
    public ArrayList<Integer> minHeightRoot(
            ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<Integer> result = new ArrayList<>();

        // Special case: single node
        if (V == 1) {
            result.add(0);
            return result;
        }

        int[] degree = new int[V];
        Queue<Integer> queue = new LinkedList<>();

        // Calculate degree and identify leaf nodes
        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        int remaining = V;

        // Remove leaves until at most 2 nodes remain
        while (remaining > 2) {

            int size = queue.size();

            remaining -= size;

            // Remove all leaves of current layer
            for (int i = 0; i < size; i++) {

                int leaf = queue.poll();

                for (int neighbour : adj.get(leaf)) {

                    degree[neighbour]--;

                    // New leaf discovered
                    if (degree[neighbour] == 1) {
                        queue.offer(neighbour);
                    }
                }

                degree[leaf] = 0;
            }
        }

        // Remaining nodes are the tree centres
        while (!queue.isEmpty()) {
            result.add(queue.poll());
        }

        return result;
    }
}
