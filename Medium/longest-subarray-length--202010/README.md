# Longest Subarray Length

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/longest-subarray-length--202010/1](https://www.geeksforgeeks.org/problems/longest-subarray-length--202010/1)  
**Problem ID:** `911998`  
**Slug:** `longest-subarray-length--202010`  
**Accepted Submission Date:** `2026-11-29 11:36:43`  

---

## Problem Statement

Given an array of integers arr[], find the length of the longest subarray such that all the elements of the subarray are smaller than or equal to the length of the subarray. 

Examples:

```
Input: arr[] = [1, 2, 3]
Output: 3
Explanation: The longest subarray is the entire array itself, which has a length of 3. All elements in the subarray are less than or equal to 3.
```

```
Input: arr[] = [6, 4, 2, 5]
Output: 0
Explanation: There is no subarray where all elements are less than or equal to the length of the subarray. The longest subarray is empty, which has a length of 0.
```
Constraints:
1 <= arr.size() <= 105
1 <= arr[i] <= 109

---

## Solution & Approach

### Approach Explanation

Sparse Table with Range Maximum Query & Divide and Conquer:
1. Precompute log values and build a Sparse Table `st[levels][n]` storing indices of range maximums in O(n log n).
2. Use a stack to process candidate ranges `[left, right]`.
3. For range `[left, right]` of length `len`, query index `maxIndex` of the maximum element in O(1).
4. If `arr[maxIndex] <= len`, the entire subarray is valid; update `answer = max(answer, len)`.
5. Otherwise, `arr[maxIndex]` cannot be part of any valid subarray; split the range into `[left, maxIndex - 1]` and `[maxIndex + 1, right]` and push to stack.

### Complexity Analysis
- **Time Complexity:** O(n log n)
- **Auxiliary Space:** O(n log n)

---

## Source Code

```java
import java.util.*;

class Solution {

    public int longestSubarray(int[] arr) {

        int n = arr.length;

        int[] log = new int[n + 1];

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }

        int levels = log[n] + 1;

        // Sparse table stores indices of maximum elements
        int[][] st = new int[levels][n];

        for (int i = 0; i < n; i++) {
            st[0][i] = i;
        }

        // Build sparse table
        for (int j = 1; j < levels; j++) {

            int len = 1 << j;
            int half = len / 2;

            for (int i = 0; i + len <= n; i++) {

                int a = st[j - 1][i];
                int b = st[j - 1][i + half];

                st[j][i] = arr[a] >= arr[b] ? a : b;
            }
        }

        // Find index of maximum element in any range
        int answer = 0;

        ArrayDeque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{0, n - 1});

        while (!stack.isEmpty()) {

            int[] range = stack.pop();

            int left = range[0];
            int right = range[1];

            if (left > right) {
                continue;
            }

            int len = right - left + 1;

            int j = log[len];

            int a = st[j][left];
            int b = st[j][right - (1 << j) + 1];

            int maxIndex = arr[a] >= arr[b] ? a : b;

            // Entire segment is valid
            if (arr[maxIndex] <= len) {

                answer = Math.max(answer, len);

            } else {

                // Maximum element cannot belong to a valid subarray
                stack.push(new int[]{left, maxIndex - 1});
                stack.push(new int[]{maxIndex + 1, right});
            }
        }

        return answer;
    }
}
```
