# Generate Permutations of an array

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/generate-permutations-of-an-array/1](https://www.geeksforgeeks.org/problems/generate-permutations-of-an-array/1)  
**Problem ID:** `912451`  
**Slug:** `generate-permutations-of-an-array`  
**Topic Tags:** `Backtracking, Arrays, Recursion`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 21:26:13 IST`  
**Submission ID:** `7778a141-f434-47f7-8d61-7928f55d6ee7`  

---

## Problem Summary

Given an array `arr`, generate all permutations of its elements.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use backtracking with a `used[]` boolean array:
1. Maintain `current` list of chosen elements.
2. When `current.size() == arr.length`, add a copy of `current` to `result`.
3. Iterate `i` from `0` to `arr.length - 1`; if `!used[i]`, mark `used[i] = true`, append `arr[i]`, recurse, then unmark and pop on backtrack.

### Complexity Analysis
- **Time Complexity:** O(N! * N)
- **Auxiliary Space:** O(N) for `used[]`, `current`, and recursion stack (excluding output)

---

## Original Solution

- [`Solution.java`](./Solution.java)
