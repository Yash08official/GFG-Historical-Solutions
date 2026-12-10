# Equal Partition

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/tug-of-war--122234/1](https://www.geeksforgeeks.org/problems/tug-of-war--122234/1)  
**Problem ID:** `912649`  
**Slug:** `tug-of-war--122234`  
**Topic Tags:** `Backtracking, Arrays, Recursion`  
**Accepted Language:** `Java`  
**Accepted Submission Date:** `2026-12-09 21:24:58 IST`  
**Submission ID:** `d7a478d8-f479-447a-a711-e03eae8f59ea`  

---

## Problem Summary

Partition an array `arr` of size `n` into two subsets of size `n / 2` and `n - n / 2` such that both subsets have equal sum (`totalSum / 2`), returning the two subsets.

*(Detailed GFG statement examples and constraints were not separately scraped in this session.)*

---

## Solution & Approach

### Approach Explanation

Use Meet-in-the-Middle bitmask enumeration:
1. Split `arr` into two halves of sizes `firstSize = n / 2` and `secondSize = n - n / 2`.
2. Enumerate all `2^firstSize` subsets of the first half, storing `map[count].putIfAbsent(sum, mask)`.
3. Enumerate all `2^secondSize` subsets of the second half; for each `(sum, count)`, look up `remainingCount = (n / 2) - count` and `remainingSum = (totalSum / 2) - sum` in `map`.
4. On match, reconstruct `subset1` from the two masks and `subset2` from the unselected elements.

### Complexity Analysis
- **Time Complexity:** O(2^(N / 2) * N)
- **Auxiliary Space:** O(2^(N / 2)) for the subset sum hash maps

---

## Original Solution

- [`Solution.java`](./Solution.java)
