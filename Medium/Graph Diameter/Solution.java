
import java.util.*;

class Solution {

    public int diameter(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        // First BFS: Find the farthest node from 0
        int[] first = bfs(0, adj, n);

        int farthestNode = first[0];

        // Second BFS: Find the diameter
        int[] second = bfs(farthestNode, adj, n);

        return second[1];
    }

    private int[] bfs(
        int start,
        ArrayList<ArrayList<Integer>> adj,
        int n
    ) {

        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited[start] = true;

        int farthestNode = start;
        int maxDistance = 0;

        int[] distance = new int[n];
        Arrays.fill(distance, -1);

        distance[start] = 0;

        while (!queue.isEmpty()) {

            int node = queue.poll();

            if (distance[node] > maxDistance) {
                maxDistance = distance[node];
                farthestNode = node;
            }

            for (int neighbor : adj.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;

                    distance[neighbor] = distance[node] + 1;

                    queue.offer(neighbor);
                }
            }
        }

        return new int[]{farthestNode, maxDistance};
    }
}
