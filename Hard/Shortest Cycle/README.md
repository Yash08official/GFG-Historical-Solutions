# Shortest Cycle

**Difficulty:** `Hard`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/shortest-cycle/1](https://www.geeksforgeeks.org/problems/shortest-cycle/1)  
**Problem ID:** `913758`  
**Slug:** `shortest-cycle`  
**Topic Tags:** `Graph, DFS, BFS`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-10 11:33:40 IST (Repeated Accepted; First Accepted: 2026-10-27 21:54:04 IST)`  
**Submission ID:** `c617206e-7501-4127-a096-22828b3ef404`  

---

## Problem Summary

Given an undirected unweighted graph with `V` vertices, find the length of the shortest cycle in the graph, or return `-1` if the graph is acyclic.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Run BFS from every vertex `i = 0 .. V - 1`:
1. Maintain distance `d[]` and parent `p[]` arrays initialized to `-1`.
2. When exploring edge `(u, v)`, if `d[v] == -1`, set `d[v] = d[u] + 1`, `p[v] = u`, and enqueue `v`.
3. If `v` is already visited and `p[u] != v`, a cycle of length `d[u] + d[v] + 1` is found; update the minimum cycle length.

### Complexity Analysis
- **Time Complexity:** O(V * (V + E))
- **Auxiliary Space:** O(V)

---

## Original Solution

- [`Solution.java`](./Solution.java)
