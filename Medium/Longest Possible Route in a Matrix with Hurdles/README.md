# Longest Possible Route in a Matrix with Hurdles

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/longest-possible-route-in-a-matrix-with-hurdles/1](https://www.geeksforgeeks.org/problems/longest-possible-route-in-a-matrix-with-hurdles/1)  
**Problem ID:** `709901`  
**Slug:** `longest-possible-route-in-a-matrix-with-hurdles`  
**Topic Tags:** `Matrix, Backtracking`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-10 19:57:53 IST`  
**Submission ID:** `abc0baa4-e306-46cf-ba31-2bd7fbb45b65`  

---

## Problem Summary

Given an N x M matrix of 0s (hurdles) and 1s (open cells), a source cell (xs, ys), and a destination cell (xd, yd), find the length of the longest possible simple path from source to destination without revisiting any cell. Return -1 if no path exists.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use Depth-First Search (DFS) with backtracking:
1. If either the source or destination cell is blocked (`0`), immediately return `-1`.
2. Track visited cells with a `visited[n][m]` boolean matrix and maintain a global `maxLength`.
3. At `(x, y)`, if `(x, y) == (xd, yd)`, update `maxLength = Math.max(maxLength, length)`.
4. Otherwise mark `visited[x][y] = true`, recursively explore all 4 orthogonal neighbors that are in bounds, unblocked (`mat[nx][ny] == 1`), and unvisited, then unmark `visited[x][y] = false` on backtrack.

### Complexity Analysis
- **Time Complexity:** O(4^(N * M)) in the worst case (exploring all simple paths)
- **Auxiliary Space:** O(N * M) for the `visited` matrix and recursion stack

---

## Original Solution

- [`Solution.java`](./Solution.java)
