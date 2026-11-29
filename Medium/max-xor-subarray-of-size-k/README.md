# Max Xor Subarray of size K

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/max-xor-subarray-of-size-k/1](https://www.geeksforgeeks.org/problems/max-xor-subarray-of-size-k/1)  
**Problem ID:** `906883`  
**Slug:** `max-xor-subarray-of-size-k`  
**Accepted Submission Date:** `2026-11-29 11:37:47`  

---

## Problem Statement

Given an array of integers arr[]  and a number k. Return the maximum xor of a subarray of size k.

Note: A subarray is a contiguous part of any given array.

Examples:

```
Input: arr[] = [2, 5, 8, 1, 1, 3], k = 3
Output: 15
Explanation: arr[0] ^ arr[1] ^ arr[2] = 15, which is maximum.
```

```
Input: arr[] = [1, 2, 4, 5, 6] , k = 2
Output: 6
Explanation: arr[1] ^ arr[2] = 6, which is maximum.
```
Constraints:
1 <= arr.size() <= 106
0 <= arr[i] <= 106
1 <= k <= arr.size()

---

## Solution & Approach

### Approach Explanation

Sliding Window XOR:
1. Compute XOR of the first window of size `k` (`arr[0] ^ ... ^ arr[k-1]`).
2. Slide window from index `k` to `n - 1`.
3. Update current XOR by XORing out leaving element `arr[i - k]` and XORing in entering element `arr[i]`.
4. Track maximum XOR encountered across all windows.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {

        int n = arr.length;

        int currentXor = 0;

        // Calculate XOR of first window
        for (int i = 0; i < k; i++) {
            currentXor ^= arr[i];
        }

        int maxXor = currentXor;

        // Slide the window
        for (int i = k; i < n; i++) {

            // Remove the outgoing element
            currentXor ^= arr[i - k];

            // Add the incoming element
            currentXor ^= arr[i];

            maxXor = Math.max(maxXor, currentXor);
        }

        return maxXor;
    }
}
```
