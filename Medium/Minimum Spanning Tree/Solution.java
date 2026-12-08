
import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        // Store {weight, vertex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, 0});

        int totalWeight = 0;
        int count = 0;

        while (!pq.isEmpty() && count < V) {

            int[] current = pq.poll();

            int weight = current[0];
            int node = current[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            totalWeight += weight;
            count++;

            for (ArrayList<Integer> edge : adj.get(node)) {

                int neighbour = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[neighbour]) {
                    pq.offer(new int[]{edgeWeight, neighbour});
                }
            }
        }

        return totalWeight;
    }
}
