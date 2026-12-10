# Unique K-Number Sum

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/combination-sum-iii--111703/1](https://www.geeksforgeeks.org/problems/combination-sum-iii--111703/1)  
**Problem ID:** `912450`  
**Slug:** `combination-sum-iii--111703`  
**Topic Tags:** `Backtracking, Arrays, Recursion`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 21:27:29 IST`  
**Submission ID:** `02e3a643-24a9-445e-b97a-ce490f5b347f`  

---

## Problem Summary

Find all valid combinations of `k` distinct numbers from `1` to `9` that sum up to `n`.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use bounded backtracking:
1. Start from `start = 1` with `target = n` and `k` elements needed.
2. When `current.size() == k`, add `current` to `result` if `target == 0` and return.
3. Loop `i` from `start` to `9` (breaking early if `i > target`), append `i`, recurse with `i + 1` and `target - i`, and backtrack.

### Complexity Analysis
- **Time Complexity:** O(C(9, k) * k)
- **Auxiliary Space:** O(k) auxiliary recursion stack (excluding output)

---

## Original Solution

- [`Solution.java`](./Solution.java)
