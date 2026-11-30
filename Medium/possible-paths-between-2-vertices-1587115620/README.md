# Count Paths Between Two Vertices

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1](https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)  
**Problem ID:** `701246`  
**Slug:** `possible-paths-between-2-vertices-1587115620`  
**Accepted Submission Date:** `2026-11-30 10:40:01`  

---

## Problem Statement

Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[i] contains all vertices reachable from vertex i through a directed edge. 

You are also given two vertices u and v, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.

Note: Since the number of distinct paths can be very large, return modulo 109 + 7.

Examples:

```
Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4
Output: 4
Explanation: 

There are 4 paths from 0 to 4.
0 -> 4
0 -> 1 -> 4
0 -> 2 -> 4
0 -> 1 -> 3 -> 2 -> 4.

```

```
Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3
Output: 3
Explanation:

There are 3 paths from 0 to 3.
0 -> 3
0 -> 1 -> 3
0 -> 1 -> 2 -> 3.

```

---

## Solution & Approach

### Approach Explanation

Topological Sort (Kahn's Algorithm) with Dynamic Programming:
1. Compute indegrees for all vertices in the Directed Acyclic Graph (DAG).
2. Push all vertices with indegree 0 into a queue to process vertices in topological order.
3. Maintain `dp[i]` representing the total number of distinct paths from source `u` to vertex `i`, initializing `dp[u] = 1`.
4. For each vertex dequeued, propagate `dp[node]` to all its outgoing neighbors: `dp[neighbor] = (dp[neighbor] + dp[node]) % MOD`.
5. Decrement indegree of neighbors, pushing them to the queue when indegree becomes 0.
6. Return `dp[v]`.

### Complexity Analysis
- **Time Complexity:** O(V + E)
- **Auxiliary Space:** O(V)

---

## Source Code

```java
import java.util.*;

class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int MOD = 1000000007;

        int[] indegree = new int[n];

        // Calculate indegree of every vertex
        for (int i = 0; i < n; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Topological sorting using Kahn's algorithm
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // dp[i] = number of paths from u to vertex i
        long[] dp = new long[n];
        dp[u] = 1;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {

                // Add paths reaching node to paths reaching neighbor
                dp[neighbor] = (dp[neighbor] + dp[node]) % MOD;

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return (int) dp[v];
    }
}
```
