# Minimum Edges Between Two Vertices

**Difficulty:** `Easy`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1](https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1)  
**Problem ID:** `913858`  
**Slug:** `minimum-number-of-edges-between-two-vertices`  
**Accepted Submission Date:** `2026-11-29 11:12:34`  

---

## Problem Statement

Given an undirected graph represented by an adjacency list adj[][] and two vertices u and v, find the minimum number of edges in a path from vertex u to vertex v. 

If no path exists between the two vertices, return -1.

Examples:

```
Input: adj[][] = [[1], [0, 2], [1, 3], [2, 4, 5], [3, 5], [4, 3]], u = 2, v = 5

Output: 2
Explanation: The path between vertex 2 and vertex 5: 2 -> 3 -> 5, has 2 edges.

```

```
Input: adj[][] = [[2, 3], [2], [1, 0], [0], [5], [4]], u = 1, v = 5

Output: -1
Explanation: There is no path between the two vertices.
```

---

## Solution & Approach

### Approach Explanation

Breadth-First Search (BFS) Traversal:
1. Initialize distance array `dist` with -1 for all vertices, setting `dist[u] = 0`.
2. Use a queue to explore vertices layer-by-layer starting from source vertex `u`.
3. When vertex `v` is dequeued, return `dist[v]`.
4. For unvisited neighbors (`dist[neighbor] == -1`), record distance `dist[current] + 1` and push to queue.
5. If the queue is exhausted without reaching `v`, return -1.

### Complexity Analysis
- **Time Complexity:** O(V + E)
- **Auxiliary Space:** O(V)

---

## Source Code

```java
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
```
