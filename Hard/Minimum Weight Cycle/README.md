# Minimum Weight Cycle

**Difficulty:** `Hard`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1](https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1)  
**Problem ID:** `893268`  
**Slug:** `minimum-weight-cycle`  
**Topic Tags:** `Graph`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 20:05:35 IST (Repeated Accepted; First Accepted: 2026-10-31 19:45:53 IST)`  
**Submission ID:** `ddd082b3-7567-4b04-82c4-a18eee387482`  

---

## Problem Summary

Given a weighted undirected graph with `V` vertices, find the minimum total weight of any simple cycle in the graph, or return `-1` if no cycle exists.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use Floyd-Warshall with cycle detection:
1. Maintain `weight[u][v]` (minimum direct edge weight) and `dist[u][v]` (shortest path using intermediate vertices `< k`).
2. Before relaxing through vertex `k`, for all `i < k` and `j < i`, check `dist[i][j] + weight[i][k] + weight[k][j]` to find the minimum-weight cycle containing `k` as its highest-indexed vertex.
3. Then perform the standard Floyd-Warshall relaxation using intermediate vertex `k`.

### Complexity Analysis
- **Time Complexity:** O(V^3)
- **Auxiliary Space:** O(V^2)

---

## Original Solution

- [`Solution.java`](./Solution.java)
