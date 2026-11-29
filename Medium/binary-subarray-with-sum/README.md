# Binary subarray sum

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/binary-subarray-with-sum/1](https://www.geeksforgeeks.org/problems/binary-subarray-with-sum/1)  
**Problem ID:** `712151`  
**Slug:** `binary-subarray-with-sum`  
**Accepted Submission Date:** `2026-11-29 11:25:38`  

---

## Problem Statement

Given a binary array arr[] and an integer target, return the number of non-empty subarrays with a sum equal to the target.

A subarray is the contiguous part of the array.

Examples:

```
Input: arr[] = [1, 0, 1, 0, 1], target = 2
Output: 4
Explanation: There are four subarrays with sum equal to target: arr[0..2], arr[0..3], arr[1..4], arr[2..4].
```

```
Input: arr[] = [1, 1, 0, 1, 1], target = 5
Output: 0
Explanation: There are no subarrays with sum target.
```
Constraints:
1 <= arr.size() <= 106
1 <= target <= arr.size()
0 <= arr[i] <= 1

---

## Solution & Approach

### Approach Explanation

Sliding Window Difference (At Most K):
1. Count of subarrays with sum equal to `target` equals `countAtMost(target) - countAtMost(target - 1)`.
2. For `countAtMost(limit)`: expand window with `right`, adding `arr[right]` to `windowSum`.
3. Shrink window from `left` while `windowSum > limit`.
4. At each step, all subarrays ending at `right` with start from `left` to `right` have sum <= limit (`right - left + 1`).

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {

    public int numberOfSubarrays(int[] arr, int target) {

        return countAtMost(arr, target)
             - countAtMost(arr, target - 1);
    }

    private int countAtMost(int[] arr, int limit) {

        if (limit < 0) {
            return 0;
        }

        int left = 0;
        int windowSum = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            windowSum += arr[right];

            while (windowSum > limit) {
                windowSum -= arr[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
```
