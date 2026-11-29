# Smallest Window Length with All

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/smallest-distant-window3132/1](https://www.geeksforgeeks.org/problems/smallest-distant-window3132/1)  
**Problem ID:** `703202`  
**Slug:** `smallest-distant-window3132`  
**Accepted Submission Date:** `2026-11-29 11:46:49`  

---

## Problem Statement

Given a string s, your task is to find the length of the smallest window that contains all the characters of the given string at least once.

Example:

```
Input: s = "aabcbcdbca"
Output: 4
Explanation: Sub-String "dbca" has the smallest length that contains all the characters of string s.

```

```
Input: s = "aaab"
Output: 2
Explanation: Sub-String "ab" has the smallest length that contains all the characters of string s.
```

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: There are multiple substring with smallest length that contains all characters of string s, "eksforg" and "ksforge". 
```

---

## Solution & Approach

### Approach Explanation

Sliding Window Two Pointers:
1. Find total number of distinct characters in `s` (`distinct`).
2. Expand `right`, maintaining window character frequencies and count of distinct characters in window.
3. When `count == distinct`, update `minLength = min(minLength, right - left + 1)` and shrink window from `left` while maintaining all distinct characters.
4. Return `minLength`.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int findSubString(String s) {
        int n = s.length();

        int[] freq = new int[26];

        // Count distinct characters in the string
        int distinct = 0;

        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';

            if (freq[index] == 0) {
                distinct++;
            }

            freq[index]++;
        }

        // Reset frequency array for sliding window
        int[] window = new int[26];

        int left = 0;
        int count = 0;
        int minLength = n;

        for (int right = 0; right < n; right++) {

            int index = s.charAt(right) - 'a';

            if (window[index] == 0) {
                count++;
            }

            window[index]++;

            // When all distinct characters are present
            while (count == distinct) {

                minLength = Math.min(minLength, right - left + 1);

                int leftIndex = s.charAt(left) - 'a';
                window[leftIndex]--;

                if (window[leftIndex] == 0) {
                    count--;
                }

                left++;
            }
        }

        return minLength;
    }
}
```
