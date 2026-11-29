# Subarrays Product Less than K

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/count-the-subarrays-having-product-less-than-k1708/1](https://www.geeksforgeeks.org/problems/count-the-subarrays-having-product-less-than-k1708/1)  
**Problem ID:** `703804`  
**Slug:** `count-the-subarrays-having-product-less-than-k1708`  
**Accepted Submission Date:** `2026-11-29 11:45:46`  

---

## Problem Statement

Given an integer array arr[] of positive numbers, the task is to find the number of possible contiguous subarrays having product less than k. 

Examples:

```
Input : k = 10, arr[] = [1, 2, 3, 4]
Output : 7
Explanation:
The contiguous subarrays whose product is less than 10 are [1], [2], [3], [4], [1, 2], [2, 3], and [1, 2, 3]. Therefore, the total number of valid contiguous subarrays is 7.
```

```
Input: k = 100, arr[] = [1, 9, 2, 8, 6, 4, 3]
Output: 16
Explanation: There are 16 contiguous subarrays whose product of elements is strictly less than 100. 
```
Constraints:
1 <= n <= 105
1 <= k <= 105
1 <= arr[i] <= 103

---

## Solution & Approach

### Approach Explanation

Sliding Window Multiplicative Two-Pointers:
1. If `k <= 1`, no subarray of positive integers can have product < k (return 0).
2. Expand `right`, multiplying `product *= arr[right]`.
3. While `product >= k` and `left <= right`, divide `product /= arr[left]` and advance `left`.
4. All subarrays ending at `right` from `left` to `right` have product < k; add `right - left + 1` to total count.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int countSubarray(int[] arr, int k) {
        if (k <= 1) {
            return 0;
        }

        int left = 0;
        long product = 1;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            // Include current element
            product *= arr[right];

            // Shrink window while product is >= k
            while (product >= k) {
                product /= arr[left];
                left++;
            }

            // Count all valid subarrays ending at right
            count += right - left + 1;
        }

        return (int) count;
    }
}
```
