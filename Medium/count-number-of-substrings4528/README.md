# Substrings with K Distinct

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/count-number-of-substrings4528/1](https://www.geeksforgeeks.org/problems/count-number-of-substrings4528/1)  
**Problem ID:** `702992`  
**Slug:** `count-number-of-substrings4528`  
**Accepted Submission Date:** `2026-11-29 11:48:56`  

---

## Problem Statement

You are given a string s consisting of lowercase characters and an integer k, You have to count all possible substrings that have exactly k distinct characters.

Examples :

```
Input: s = "abc", k = 2
Output: 2
Explanation: Possible substrings are ["ab", "bc"]

```

```
Input: s = "aba", k = 2
Output: 3
Explanation: Possible substrings are ["ab", "ba", "aba"]
```

```
Input: s = "aa", k = 1
Output: 3
Explanation: Possible substrings are ["a", "a", "aa"]
```

---

## Solution & Approach

### Approach Explanation

Sliding Window Difference (At Most K Distinct):
1. Substrings with exactly `k` distinct characters equals `countAtMostK(k) - countAtMostK(k - 1)`. 
2. In `countAtMostK(limit)`: expand `right` and maintain character frequencies in array of size 26.
3. While `distinct > limit`, decrement frequency of `s[left]`, decrement `distinct` if 0, and advance `left`.
4. Add `right - left + 1` valid substrings ending at `right` to cumulative count.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int countSubstr(String s, int k) {
        return countAtMostK(s, k) - countAtMostK(s, k - 1);
    }

    private int countAtMostK(String s, int k) {
        if (k == 0) {
            return 0;
        }

        int[] freq = new int[26];

        int left = 0;
        int distinct = 0;
        long count = 0;

        for (int right = 0; right < s.length(); right++) {

            // Add the current character
            int index = s.charAt(right) - 'a';

            if (freq[index] == 0) {
                distinct++;
            }

            freq[index]++;

            // Shrink window if distinct characters exceed k
            while (distinct > k) {
                int leftIndex = s.charAt(left) - 'a';

                freq[leftIndex]--;

                if (freq[leftIndex] == 0) {
                    distinct--;
                }

                left++;
            }

            // Count valid substrings ending at right
            count += right - left + 1;
        }

        return (int) count;
    }
}
```
