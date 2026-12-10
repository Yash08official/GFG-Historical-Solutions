# Unique Partitions of a Number

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/unique-partitions1041/1](https://www.geeksforgeeks.org/problems/unique-partitions1041/1)  
**Problem ID:** `704726`  
**Slug:** `unique-partitions1041`  
**Topic Tags:** `Recursion, Backtracking`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 21:31:16 IST`  
**Submission ID:** `7ff3919f-ab19-47f5-9c31-056e2b2cbb2e`  

---

## Problem Summary

Given a positive integer `n`, generate all unique integer partitions of `n` in non-increasing order within each partition and in reverse lexicographical order overall.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use recursive backtracking:
1. Maintain `remaining` sum and `max` (the largest part allowed next, ensuring non-increasing order and uniqueness).
2. When `remaining == 0`, add a copy of `current` to `result`.
3. Iterate `i` from `Math.min(remaining, max)` down to `1`, append `i`, recurse with `(remaining - i, i)`, and remove `i` on backtrack.

### Complexity Analysis
- **Time Complexity:** O(P(n) * n) where P(n) is the partition function of n
- **Auxiliary Space:** O(n) auxiliary recursion stack (excluding output list)

---

## Original Solution

- [`Solution.java`](./Solution.java)
