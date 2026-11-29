# Minimum Removals for Target Sum

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/minimum-removals-for-target-sum/1](https://www.geeksforgeeks.org/problems/minimum-removals-for-target-sum/1)  
**Problem ID:** `883232`  
**Slug:** `minimum-removals-for-target-sum`  
**Accepted Submission Date:** `2026-11-29 11:21:36`  

---

## Problem Statement

You are given an array of positive integers arr[] and an integer k. In one operation, you can remove either the leftmost or the rightmost element from the array. After each operation, the size of arr[] will be reduced by one.
You have to determine the minimum number of operations required to make the total sum of removed elements exactly equal to k. If it is not possible to achieve this, return -1.

Examples:

```
Input: arr[] = [3, 4, 1, 3, 2], k = 5
Output: 2
Explanation: Removing 3 from left and 2 from right gives a sum of 5 in 2 operations.
```

```
Input: arr[] = [5, 3, 4, 6, 2], k = 6
Output: -1
Explanation: It is impossible to achieve the sum of removed elements as 6.
```

```
Input: arr[] = [1, 1, 3, 1, 2], k = 4
Output: 3
Explanation: Removing 1, 1 from left and 2 from right gives a sum of 4 in 3 operation.
```
Constraints:
1 <= arr.size() <= 105
1 <= arr[i] <= 104
1 <= k <= 109

---

## Solution & Approach

### Approach Explanation

Complementary Sliding Window (Longest Subarray with Target Sum):
1. Total sum of removed elements being `k` is equivalent to finding the longest contiguous subarray whose sum equals `totalSum - k`.
2. If `target = totalSum - k < 0`, impossible (return -1). If `target == 0`, remove all elements (return n).
3. Use two pointers `left` and `right` to find the maximum length of a subarray whose sum equals `target`.
4. If found with length `maxLength`, minimum removals is `n - maxLength`; otherwise return -1.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int minRemovals(int[] arr, int k) {

        int n = arr.length;
        long totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        long target = totalSum - k;

        // If target is negative, it is impossible
        if (target < 0) {
            return -1;
        }

        // If target is zero, remove the entire array
        if (target == 0) {
            return n;
        }

        int left = 0;
        long windowSum = 0;
        int maxLength = -1;

        for (int right = 0; right < n; right++) {

            windowSum += arr[right];

            while (windowSum > target && left <= right) {
                windowSum -= arr[left];
                left++;
            }

            if (windowSum == target) {
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }

        return maxLength == -1 ? -1 : n - maxLength;
    }
}
```
