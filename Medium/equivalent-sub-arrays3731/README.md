# Subarrays Covering All Distinct

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/equivalent-sub-arrays3731/1](https://www.geeksforgeeks.org/problems/equivalent-sub-arrays3731/1)  
**Problem ID:** `702762`  
**Slug:** `equivalent-sub-arrays3731`  
**Accepted Submission Date:** `2026-11-29 11:23:41`  

---

## Problem Statement

You are given an integer array arr[]. Count the number of subarrays whose count of distinct is exactly the same as the count of distinct in the entire array.

Examples:

```
Input: arr[] = [2, 1, 3, 2, 3]
Output: 5
Explanation:
The entire array contains 3 distinct elements: [1, 2, 3].
The subarrays that also contain all 3 distinct elements are:
arr[0..2] = [2, 1, 3]
arr[0..3] = [2, 1, 3, 2]
arr[0..4] = [2, 1, 3, 2, 3]
arr[1..3] = [1, 3, 2]
arr[1..4] = [1, 3, 2, 3]
Hence, the total number of such subarrays is 5.
```

```
Input: arr[] = [2, 4, 4, 2, 4]
Output: 9
Explanation: The entire array contains 2 distinct elements: [2, 4]. 
Therefore, we need to count all subarrays that contain both 2 and 4.
The valid subarrays are:
arr[0..1] = [2, 4]
arr[0..2] = [2, 4, 4]
arr[0..3] = [2, 4, 4, 2]
arr[0..4] = [2, 4, 4, 2, 4]
arr[1..3] = [4, 4, 2]
arr[1..4] = [4, 4, 2, 4]
arr[2..3] = [4, 2]
arr[2..4] = [4, 2, 4]
arr[3..4] = [2, 4]
Hence, the total number of such subarrays is 9.
```
Constraints:
1 <= n <= 104, where n is the size of array
1 <= arr[i] <= 104

---

## Solution & Approach

### Approach Explanation

Sliding Window with Hash Map:
1. Count total distinct elements in the array using a HashSet (`totalDistinct`).
2. Expand sliding window with `right` pointer, recording frequencies in a HashMap.
3. When `map.size() == totalDistinct`, every subarray ending from `right` to `n - 1` with this start is also valid; add `n - right` to answer.
4. Shrink window from `left`, updating frequencies, until distinct count falls below `totalDistinct`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(n)

---

## Source Code

```java
import java.util.*;

class Solution {
    public int countAllDistinct(int[] arr) {

        int n = arr.length;

        // Count distinct elements in the entire array
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int totalDistinct = set.size();

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int distinct = 0;
        long answer = 0;

        for (int right = 0; right < n; right++) {

            int num = arr[right];

            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) == 1) {
                distinct++;
            }

            while (distinct == totalDistinct) {

                answer += n - right;

                int leftNum = arr[left];

                map.put(leftNum, map.get(leftNum) - 1);

                if (map.get(leftNum) == 0) {
                    distinct--;
                    map.remove(leftNum);
                }

                left++;
            }
        }

        return (int) answer;
    }
}
```
