# Subarrays with Max in Range

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1](https://www.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1)  
**Problem ID:** `702699`  
**Slug:** `number-of-subarrays-with-maximum-values-in-given-range5949`  
**Accepted Submission Date:** `2026-11-29 11:39:16`  

---

## Problem Statement

Given an integer array arr[] and two integers l and r. Find the count of subarrays where the maximum element in that subarray is in range [l, r]. In other words, the max element is at least l and at most r.

Examples :

```
Input: arr[] = [1, 2, 3, 4, 5], l = 2, r = 5
Output: 14
Explanation: Valid subarrays are: [2], [3], [4], [5], [1, 2], [2, 3], [3, 4], [4, 5], [1, 2, 3], [2, 3, 4], [3, 4, 5], [1, 2, 3, 4], [2, 3, 4, 5], [1, 2, 3, 4, 5].
```

```
Input: arr[] = [3, 1, 6, 4], l = 3, r = 6
Output: 9
Explanation: Valid subarrays are: [3], [6], [4], [3, 1], [1, 6], [6, 4], [3, 1, 6], [1, 6, 4], [3, 1, 6, 4].
```

```
Input: arr[] = [1, 2, 3, 4], l = 5, r = 7
Output: 0
Explanation: There is no subarray where the maximum is at least 5 and at most 7.
```
Constraints:
1 <= arr.size() <= 65000
1 <= arr[i] <= 109
1 <= l <= r <= 109

---

## Solution & Approach

### Approach Explanation

Inclusion-Exclusion on Maximum Element:
1. Subarrays with maximum in `[l, r]` equals `countAtMost(r) - countAtMost(l - 1)`.
2. In `countAtMost(limit)`: iterate `right` through array. If `arr[right] > limit`, reset `left = right + 1`.
3. Subarrays ending at `right` with all elements <= limit is `right - left + 1`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {

    public int countSubarrays(int[] arr, int l, int r) {

        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int limit) {

        int left = 0;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] > limit) {
                left = right + 1;
            }

            count += right - left + 1;
        }

        return (int) count;
    }
}
```
