
import java.util.*;

class Solution {
    int reachableRooms(int n, int[][] gates) {
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        ArrayList<Integer>[] rev = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }

        for (int[] e : gates) {
            adj[e[0]].add(e[1]);
            rev[e[1]].add(e[0]);
        }

        boolean[] visited = new boolean[n + 1];
        ArrayList<Integer> order = new ArrayList<>();

        // First pass: iterative DFS to compute finishing order.
        for (int start = 1; start <= n; start++) {
            if (!visited[start]) {
                Stack<int[]> stack = new Stack<>();
                stack.push(new int[]{start, 0});
                visited[start] = true;

                while (!stack.isEmpty()) {
                    int[] top = stack.peek();
                    int u = top[0];

                    if (top[1] < adj[u].size()) {
                        int v = adj[u].get(top[1]++);
                        if (!visited[v]) {
                            visited[v] = true;
                            stack.push(new int[]{v, 0});
                        }
                    } else {
                        order.add(u);
                        stack.pop();
                    }
                }
            }
        }

        // Second pass: find SCCs in reverse graph.
        Arrays.fill(visited, false);
        int[] component = new int[n + 1];
        int componentCount = 0;
        int[] stack = new int[n];

        for (int i = order.size() - 1; i >= 0; i--) {
            int start = order.get(i);

            if (visited[start]) continue;

            int top = 0;
            stack[top++] = start;
            visited[start] = true;
            component[start] = componentCount;

            while (top > 0) {
                int u = stack[--top];

                for (int v : rev[u]) {
                    if (!visited[v]) {
                        visited[v] = true;
                        component[v] = componentCount;
                        stack[top++] = v;
                    }
                }
            }

            componentCount++;
        }

        // Count SCCs with no outgoing edges.
        int[] outDegree = new int[componentCount];

        for (int[] e : gates) {
            int u = e[0], v = e[1];

            if (component[u] != component[v]) {
                outDegree[component[u]]++;
            }
        }

        int sinkComponent = -1;
        int sinkCount = 0;

        for (int c = 0; c < componentCount; c++) {
            if (outDegree[c] == 0) {
                sinkComponent = c;
                sinkCount++;
            }
        }

        if (sinkCount != 1) return 0;

        int answer = 0;
        for (int u = 1; u <= n; u++) {
            if (component[u] == sinkComponent) {
                answer++;
            }
        }

        return answer;
    }
}