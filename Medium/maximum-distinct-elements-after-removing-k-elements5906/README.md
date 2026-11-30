# Maximum distinct after removing K

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/maximum-distinct-elements-after-removing-k-elements5906/1](https://www.geeksforgeeks.org/problems/maximum-distinct-elements-after-removing-k-elements5906/1)  
**Problem ID:** `703026`  
**Slug:** `maximum-distinct-elements-after-removing-k-elements5906`  
**Accepted Submission Date:** `2026-11-30 11:06:26`  

---

## Problem Statement

Given an array containing integers. The task is to find the maximum number of distinct elements after removing K elements from the array. 

Examples:

```
Input : arr[] = [5, 7, 5, 5, 1, 2, 2], k = 3
Output : 4
Explanation: Remove 2 occurrences of element 5 and 1 occurrence of element 2.

```

```
Input : arr[] = [1, 2, 3, 4, 5, 6, 7], k = 5
Output : 2

```
Constraints:
1 <= k <= n <= 105
1 <= arr[i] <= 106

---

## Solution & Approach

### Approach Explanation

Greedy Frequency Elimination via Hash Set:
1. Count total distinct elements using a HashSet (`distinct`).
2. The number of duplicate occurrences that can be safely removed without reducing distinct count is `duplicates = arr.size() - distinct`.
3. If `k <= duplicates`, all removals can target duplicate instances; the maximum distinct count remains `distinct`.
4. If `k > duplicates`, after removing all duplicates, each remaining removal (`k - duplicates`) must eliminate a distinct element; return `distinct - (k - duplicates)`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(n)

---

## Source Code

```java
import java.util.*;

class Solution {
    public int maxDistinctNum(List<Integer> arr, int k) {

        HashSet<Integer> set = new HashSet<>();

        // Count distinct elements
        for (int num : arr) {
            set.add(num);
        }

        int distinct = set.size();

        // Count duplicate occurrences
        int duplicates = arr.size() - distinct;

        // Remove duplicates first
        if (k <= duplicates) {
            return distinct;
        }

        // Remaining removals eliminate distinct elements
        return distinct - (k - duplicates);
    }
}
```
