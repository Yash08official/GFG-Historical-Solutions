# Subarrays with K Distinct Integers

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/subarrays-with-k-different-integers/1](https://www.geeksforgeeks.org/problems/subarrays-with-k-different-integers/1)  
**Problem ID:** `712195`  
**Slug:** `subarrays-with-k-different-integers`  
**Accepted Submission Date:** `2026-11-29 11:27:24`  

---

## Problem Statement

Given an array arr[] of positive integers and an integer k, find the number of subarrays in arr[] where the count of distinct integers is exactly k.

Examples:

```
Input: arr[] = [1, 2, 2, 3], k = 2Output: 4Explanation: Subarrays formed with exactly 2 different integers are: arr[0..1], arr[0..2], arr[1..3] and arr[2..3].
```

```
Input: arr[] = [3, 1, 2, 2, 3], k = 3Output: 4
Explanation: Subarrays formed with exactly 3 distinct integers are: arr[0..2], arr[0..3], arr[0..4], arr[1..4].
```

```
Input: arr[] = [1, 1, 1, 1], k = 2Output: 0
Explanation: There is no subarray having exactly 2 distinct integers.
```
Constraints:
1 <= arr.size() <= 104
1 <= k <= arr.size()
1<= arri  <= arr.size()

---

## Solution & Approach

### Approach Explanation

Sliding Window Difference (At Most K Distinct):
1. Exactly `k` distinct integers equals `countAtMost(k) - countAtMost(k - 1)`.
2. In `countAtMost(k)`, maintain a frequency map of elements in current window `[left, right]`.
3. Expand `right`, inserting into frequency map; while map size exceeds `k`, decrement and remove `arr[left]`.
4. Add `right - left + 1` to total count.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(k)

---

## Source Code

```java
import java.util.*;

class Solution {

    public int exactlyK(int arr[], int k) {

        return countAtMost(arr, k) - countAtMost(arr, k - 1);
    }

    private int countAtMost(int arr[], int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int count = 0;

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

        return count;
    }
}
```
