# Knight's Tour

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/the-knights-tour-problem/1](https://www.geeksforgeeks.org/problems/the-knights-tour-problem/1)  
**Problem ID:** `893380`  
**Slug:** `the-knights-tour-problem`  
**Topic Tags:** `Recursion, Backtracking, Puzzles`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-10 19:56:44 IST`  
**Submission ID:** `1b098fa7-8dc8-406b-b1e6-dc1c94efec1b`  

---

## Problem Summary

Given an N x N chessboard, find a valid Knight's Tour starting at `(0, 0)` that visits every square exactly once, returning the board with move numbers `0` through `N*N - 1` (or an empty list if no tour exists).

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use backtracking over the 8 possible L-shaped knight moves:
1. Initialize an `n x n` board with `-1` and set `board[0][0] = 0`.
2. Recursively try all 8 knight offsets `(dx[i], dy[i])` from the current cell `(x, y)`.
3. If `nx, ny` is in bounds and `board[nx][ny] == -1`, assign `board[nx][ny] = move` and recurse for `move + 1`.
4. When `move == n * n`, a complete tour is found; otherwise reset `board[nx][ny] = -1` (backtrack).

### Complexity Analysis
- **Time Complexity:** O(8^(N^2)) in the worst case
- **Auxiliary Space:** O(N^2) for the chessboard and recursion call stack

---

## Original Solution

- [`Solution.java`](./Solution.java)
