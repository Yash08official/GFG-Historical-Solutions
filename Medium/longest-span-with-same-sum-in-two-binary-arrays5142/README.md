# Longest Span in two Binary Arrays

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/longest-span-with-same-sum-in-two-binary-arrays5142/1](https://www.geeksforgeeks.org/problems/longest-span-with-same-sum-in-two-binary-arrays5142/1)  
**Problem ID:** `702727`  
**Slug:** `longest-span-with-same-sum-in-two-binary-arrays5142`  
**Accepted Submission Date:** `2026-11-29 11:42:06`  

---

## Problem Statement

Given two binary arrays, a1[] and a2[] of equal length. Find the length of longest common span (i, j), where i<= j such that a1[i] + a1[i+1] + .... + a1[j] =  a2[i] + a2[i+1] + ... + a2[j].

Examples:

```
Input: a1[] = [0, 1, 0, 0, 0, 0], a2[] = [1, 0, 1, 0, 0, 1]
Output: 4
Explanation: The longest span with same sum is from index 1 to 4 (0-based indexing).

```

```
Input: a1[] = [0, 1, 0, 1, 1, 1, 1], a2[] = [1, 1, 1, 1, 1, 0, 1]
Output: 6
Explanation: The longest span with same sum is from index 1 to 6 (0-based indexing).

```

```
Input: a1[] = [0, 0, 0], a2[] = [1, 1, 1]
Output: 0
Explanation: There is no span where the sum of the elements in a1[] and a2[] is equal.
```
Constraints:
1 <= a1.size() = a2.size() <= 106
0 <= a1[i], a2[i] <= 1

---

## Solution & Approach

### Approach Explanation

Prefix Difference and Hash Map:
1. Let `diff[k] = a1[k] - a2[k]`. The condition sum(a1[i..j]) == sum(a2[i..j]) is equivalent to finding longest subarray in `diff` with sum 0.
2. Maintain running cumulative difference `diff`.
3. If `diff == 0`, subarray from index 0 to `i` has equal sum (length `i + 1`).
4. Use a HashMap to store the earliest index where each running difference occurs.
5. If `diff` was seen before at index `prev`, update `maxLength = max(maxLength, i - prev)`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(n)

---

## Source Code

```java
import java.util.*;

class Solution {
    public int equalSumSpan(int[] a1, int[] a2) {

        int n = a1.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        int diff = 0;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            diff += a1[i] - a2[i];

            // Difference is zero from index 0
            if (diff == 0) {
                maxLength = i + 1;
            }

            // Difference appeared before
            else if (map.containsKey(diff)) {

                int length = i - map.get(diff);

                maxLength = Math.max(maxLength, length);
            }

            // Store only the first occurrence
            else {
                map.put(diff, i);
            }
        }

        return maxLength;
    }
}
```
