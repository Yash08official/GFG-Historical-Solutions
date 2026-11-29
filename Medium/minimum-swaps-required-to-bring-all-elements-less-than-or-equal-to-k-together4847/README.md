# Minimum Swaps to Group Elements <=  K

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-bring-all-elements-less-than-or-equal-to-k-together4847/1](https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-bring-all-elements-less-than-or-equal-to-k-together4847/1)  
**Problem ID:** `703336`  
**Slug:** `minimum-swaps-required-to-bring-all-elements-less-than-or-equal-to-k-together4847`  
**Accepted Submission Date:** `2026-11-29 11:47:44`  

---

## Problem Statement

Given an array arr and a number k. One can apply a swap operation on the array any number of times, i.e choose any two index i and j (i < j) and swap arr[i], arr[j] . Find the minimum number of swaps required to bring all the numbers less than or equal to k together, i.e. make them a contiguous subarray.

Examples :

```
Input: arr[] = [2, 1, 5, 6, 3], k = 3
Output: 1
Explanation: To bring elements 2, 1, 3 together, swap index 2 with 4 (0-based indexing), i.e. element arr[2] = 5 with arr[4] = 3 such that final array will be- arr[] = [2, 1, 3, 6, 5]

```

```
Input: arr[] = [2, 7, 9, 5, 8, 7, 4], k = 6 
Output: 2 
Explanation: To bring elements 2, 5, 4 together, swap index 0 with 2 (0-based indexing) and index 4 with 6 (0-based indexing) such that final array will be- arr[] = [9, 7, 2, 5, 4, 7, 8]

```

```
Input: arr[] = [2, 4, 5, 3, 6, 1, 8], k = 6 
Output: 0
```

---

## Solution & Approach

### Approach Explanation

Fixed-Size Sliding Window:
1. Count total elements in array that are `<= k` (`good`).
2. If `good <= 1` or `good == n`, no swaps needed (return 0).
3. In any window of size `good`, the number of elements > k represents the required swaps.
4. Count elements <= k in first window of size `good` (`count`), and slide window to find maximum `count` in any window.
5. Return `good - maxCount`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    int minSwap(int[] arr, int k) {
        int n = arr.length;

        // Count elements that are <= k
        int good = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] <= k) {
                good++;
            }
        }

        // If there are no good elements or all are good
        if (good == 0 || good == n) {
            return 0;
        }

        // Count good elements in the first window
        int count = 0;

        for (int i = 0; i < good; i++) {
            if (arr[i] <= k) {
                count++;
            }
        }

        int maxCount = count;

        // Slide the window
        for (int i = good; i < n; i++) {

            // Remove the outgoing element
            if (arr[i - good] <= k) {
                count--;
            }

            // Add the incoming element
            if (arr[i] <= k) {
                count++;
            }

            maxCount = Math.max(maxCount, count);
        }

        // Minimum swaps required
        return good - maxCount;
    }
}
```
