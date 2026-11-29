# Subarrays With At Most K Distinct

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/subarrays-with-at-most-k-distinct-integers/1](https://www.geeksforgeeks.org/problems/subarrays-with-at-most-k-distinct-integers/1)  
**Problem ID:** `884386`  
**Slug:** `subarrays-with-at-most-k-distinct-integers`  
**Accepted Submission Date:** `2026-11-29 11:31:14`  

---

## Problem Statement

You are given an array arr[] of positive integers and an integer k, find the number of subarrays in arr[] where the count of distinct integers is at most k.

Examples:

```
Input: arr[] = [1, 2, 2, 3], k = 2Output: 9Explanation: Subarrays with at most 2 distinct elements are: [1], [2], [2], [3], [1, 2], [2, 2], [2, 3], [1, 2, 2] and [2, 2, 3].
```

```
Input: arr[] = [1, 1, 1], k = 1Output: 6
Explanation: Subarrays with at most 1 distinct element are: [1], [1], [1], [1, 1], [1, 1] and [1, 1, 1].
```

```
Input: arr[] = [1, 2, 1, 1, 3, 3, 4, 2, 1], k = 2Output: 24
Explanation: There are 24 subarrays with at most 2 distinct elements.
```
Constraints:
1 <= arr.size() <= 2*104
1 <= k <= 2*104
1 <= arr[i] <= 109

---

## Solution & Approach

### Approach Explanation

Sliding Window with Hash Map:
1. Use two pointers `left` and `right` with a frequency map.
2. Expand `right`, adding `arr[right]` to map.
3. While `map.size() > k`, decrement frequency of `arr[left]`, remove if 0, and increment `left`.
4. Add `right - left + 1` valid subarrays ending at `right` to cumulative count.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(k)

---

## Source Code

```java
import java.util.*;

class Solution {
    public int countAtMostK(int arr[], int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            int num = arr[right];

            map.put(num, map.getOrDefault(num, 0) + 1);

            while (map.size() > k) {

                int leftNum = arr[left];

                map.put(leftNum, map.get(leftNum) - 1);

                if (map.get(leftNum) == 0) {
                    map.remove(leftNum);
                }

                left++;
            }

            count += right - left + 1;
        }

        return (int) count;
    }
}
```
