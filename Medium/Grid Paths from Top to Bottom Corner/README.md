# Grid Paths from Top to Bottom Corner

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/find-all-possible-paths-from-top-to-bottom/1](https://www.geeksforgeeks.org/problems/find-all-possible-paths-from-top-to-bottom/1)  
**Problem ID:** `709746`  
**Slug:** `find-all-possible-paths-from-top-to-bottom`  
**Topic Tags:** `Backtracking`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 21:28:57 IST`  
**Submission ID:** `f635762d-5c82-4f92-a6b4-69244c820e1e`  

---

## Problem Summary

Given an `n x m` matrix `mat`, find all possible paths from the top-left cell `(0, 0)` to the bottom-right cell `(n - 1, m - 1)` by moving only right or down.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use recursive DFS/backtracking:
1. Append `mat[i][j]` to `path`.
2. If `(i, j) == (n - 1, m - 1)`, record a copy of `path` into `result`, pop the last element, and return.
3. Otherwise recursively explore right `(i, j + 1)` if `j + 1 < m` and down `(i + 1, j)` if `i + 1 < n`, then remove `mat[i][j]` from `path` on backtrack.

### Complexity Analysis
- **Time Complexity:** O(C(n + m - 2, n - 1) * (n + m))
- **Auxiliary Space:** O(n + m) auxiliary recursion stack and current path (excluding output)

---

## Original Solution

- [`Solution.java`](./Solution.java)
