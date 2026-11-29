# Max Sum Subarray of Size at least K

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/largest-sum-subarray-of-size-at-least-k3121/1](https://www.geeksforgeeks.org/problems/largest-sum-subarray-of-size-at-least-k3121/1)  
**Problem ID:** `703363`  
**Slug:** `largest-sum-subarray-of-size-at-least-k3121`  
**Accepted Submission Date:** `2026-11-29 11:43:21`  

---

## Problem Statement

Given an array arr[] and an integer k, find the maximum sum among all contiguous subarrays having a length greater than or equal to k.

Examples:

```
Input: arr[] = [1, -2, 2, -3], k = 3
Output: 1
Explanation: The sub-array of length at least 3 that produces greatest sum is [1, -2, 2]
```

```
Input: arr[] = [1, 1, 1, 1, 1, 1], k = 2
Output: 6
Explanation: The sub-array of length at least 2 that produces greatest sum is [1, 1, 1, 1, 1, 1]
```

```
Input: arr[] = [-4, -2, 1, -3], k = 2
Output: -1
Explanation: The sub-array of length at least 2 that produces greatest sum is [-2, 1]
```

Constraints:
1 <= arr.size() <= 105
-104 <= arr[i] <= 104
1 <= k <= arr.size()

---

## Solution & Approach

### Approach Explanation

Sliding Window Combined with Kadane's Algorithm:
1. Compute sum of first `k` elements into `windowSum`.
2. For `i` from `k` to `n - 1`: maintain `maxEnding`, which is the maximum subarray sum ending at or before index `i - k` (using Kadane's recurrence: `maxEnding = max(arr[i-k], maxEnding + arr[i-k])`).
3. Slide the k-sized window: `windowSum += arr[i] - arr[i - k]`.
4. Current maximal sum ending at `i` is `windowSum + max(0, maxEnding)`.
5. Track overall maximum sum across all indices.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int maxSumWithK(int[] arr, int k) {
        int n = arr.length;

        int windowSum = 0;

        // Sum of the first k elements
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        int maxEnding = 0;

        for (int i = k; i < n; i++) {

            // Maximum subarray sum ending before the current window
            maxEnding = Math.max(arr[i - k], maxEnding + arr[i - k]);

            // Slide the window by one position
            windowSum += arr[i] - arr[i - k];

            // Extend the current window if the previous subarray has positive sum
            int currentSum = windowSum + Math.max(0, maxEnding);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}
```
