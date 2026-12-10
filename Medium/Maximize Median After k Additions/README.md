# Maximize Median After k Additions

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/maximize-median-after-k-additions/1](https://www.geeksforgeeks.org/problems/maximize-median-after-k-additions/1)  
**Problem ID:** `903529`  
**Slug:** `maximize-median-after-k-additions`  
**Topic Tags:** `Binary Search, Mathematics, Arrays, Searching`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 21:20:54 IST`  
**Submission ID:** `b453ae9b-e136-4dcc-96c5-9be5abc53099`  

---

## Problem Summary

Given an integer array `arr` and an integer `k`, you can increment elements at most `k` times in total. Maximize the median of the array.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Sort `arr` and binary search on the target median `target`:
1. For odd `n`, `canMake` sums `Math.max(0, target - arr[i])` for `i >= n / 2` and checks whether total cost `<= k`.
2. For even `n`, the median is `(a[mid - 1] + a[mid]) / 2`; `canMake` uses binary search over the convex cost function of raising `arr[mid - 1]` to `candidate` (requiring upper elements `>= 2 * target - candidate`) and checks whether minimum cost `<= k`.

### Complexity Analysis
- **Time Complexity:** O(N log N + log(max_val + k) * (N log N))
- **Auxiliary Space:** O(1) auxiliary space (beyond sorting)

---

## Original Solution

- [`Solution.java`](./Solution.java)
