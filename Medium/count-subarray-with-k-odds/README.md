# Count Subarrays with k Odds

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/count-subarray-with-k-odds/1](https://www.geeksforgeeks.org/problems/count-subarray-with-k-odds/1)  
**Problem ID:** `712148`  
**Slug:** `count-subarray-with-k-odds`  
**Accepted Submission Date:** `2026-11-29 11:32:28`  

---

## Problem Statement

You are given an array arr[] of positive integers and an integer k. You have to count the number of subarrays that contain exactly k odd numbers.

Examples:

```
Input: arr[] = [2, 5, 6, 9], k = 2
Output: 2
Explanation: There are 2 subarrays with 2 odds: [2, 5, 6, 9] and [5, 6, 9].
```

```
Input: arr[] = [2, 2, 5, 6, 9, 2, 11], k = 2
Output: 8
Explanation: There are 8 subarrays with 2 odds: [2, 2, 5, 6, 9], [2, 5, 6, 9], [5, 6, 9], [2, 2, 5, 6, 9, 2], [2, 5, 6, 9, 2], [5, 6, 9, 2], [6, 9, 2, 11] and [9, 2, 11].
```

---

## Solution & Approach

### Approach Explanation

Sliding Window Difference (At Most K Odds):
1. Number of subarrays with exactly `k` odds equals `countAtMost(k) - countAtMost(k - 1)`.
2. In `countAtMost(limit)`, expand `right`, incrementing `oddCount` if `arr[right]` is odd.
3. While `oddCount > limit`, decrement `oddCount` if `arr[left]` is odd and advance `left`.
4. Accumulate `right - left + 1` into answer.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {

    public int countSubarrays(int[] arr, int k) {

        return countAtMost(arr, k) - countAtMost(arr, k - 1);
    }

    private int countAtMost(int[] arr, int k) {

        int left = 0;
        int oddCount = 0;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            // Check whether current element is odd
            if (arr[right] % 2 != 0) {
                oddCount++;
            }

            // Shrink window if odd count exceeds k
            while (oddCount > k) {

                if (arr[left] % 2 != 0) {
                    oddCount--;
                }

                left++;
            }

            // Count valid subarrays ending at right
            count += right - left + 1;
        }

        return (int) count;
    }
}
```
