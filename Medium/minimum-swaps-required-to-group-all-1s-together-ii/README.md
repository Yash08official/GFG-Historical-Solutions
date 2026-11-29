# Minimum Swaps to Group 1s in Circular

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-group-all-1s-together-ii/1](https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-group-all-1s-together-ii/1)  
**Problem ID:** `712601`  
**Slug:** `minimum-swaps-required-to-group-all-1s-together-ii`  
**Accepted Submission Date:** `2026-11-29 11:18:47`  

---

## Problem Statement

Given a circular binary array arr[] consisting of only 0s and 1s, find the minimum swaps required to group all the 1s together at any position in the array.

In a circular array, the first and the last elements are considered adjacent.

Examples:

```
Input : arr[] = [1, 0, 1, 0, 1]
Output : 1
Explanation: Only 1 swap is required. Swapping index 1 and 4 will give arr[] = [1, 1, 1, 0, 0].
```

```
Input : arr[] = [1, 1, 0, 0, 1, 1]
Output : 0
Explanation: Since the array is circular, the first and last elements are considered adjacent.
```

---

## Solution & Approach

### Approach Explanation

Fixed-Size Circular Sliding Window:
1. Count total number of 1s (`totalOnes`) in `arr`.
2. If `totalOnes <= 1`, no swaps are needed (return 0).
3. The number of swaps needed for a window of size `totalOnes` is `totalOnes - count of 1s in that window`.
4. Slide the window of length `totalOnes` around the array circular using modulo arithmetic `(i + totalOnes) % n`.
5. Maintain maximum 1s seen in any window (`maxOnes`) and return `totalOnes - maxOnes`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int minSwaps(int[] arr) {

        int n = arr.length;
        int totalOnes = 0;

        // Count total number of 1s
        for (int num : arr) {
            if (num == 1) {
                totalOnes++;
            }
        }

        // No swaps needed if there are 0 or 1 ones
        if (totalOnes <= 1) {
            return 0;
        }

        // Count 1s in the first window
        int count = 0;

        for (int i = 0; i < totalOnes; i++) {
            if (arr[i] == 1) {
                count++;
            }
        }

        int maxOnes = count;

        // Slide the window circularly
        for (int i = 0; i < n; i++) {

            // Remove the element leaving the window
            if (arr[i] == 1) {
                count--;
            }

            // Add the new element entering the window
            if (arr[(i + totalOnes) % n] == 1) {
                count++;
            }

            maxOnes = Math.max(maxOnes, count);
        }

        return totalOnes - maxOnes;
    }
}
```
