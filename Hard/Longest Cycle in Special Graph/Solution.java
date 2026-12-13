
import java.util.*;

class Solution {

    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] next = new int[V];
        Arrays.fill(next, -1);

        // Build the single outgoing edge representation
        for (int i = 0; i < V; i++) {

            if (!adj.get(i).isEmpty()) {
                next[i] = adj.get(i).get(0);
            }
        }

        int[] visitTime = new int[V];
        Arrays.fill(visitTime, -1);

        int time = 0;
        int ans = -1;

        for (int i = 0; i < V; i++) {

            if (visitTime[i] != -1) {
                continue;
            }

            int startTime = time;
            int node = i;

            while (node != -1 && visitTime[node] == -1) {

                visitTime[node] = time++;
                node = next[node];
            }

            // Check whether a cycle exists in this traversal
            if (node != -1 && visitTime[node] >= startTime) {

                int cycleLength = time - visitTime[node];

                ans = Math.max(ans, cycleLength);
            }
        }

        return ans;
    }
}
