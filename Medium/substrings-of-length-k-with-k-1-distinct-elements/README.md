# K Length Substrings With k-1 Distinct

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/substrings-of-length-k-with-k-1-distinct-elements/1](https://www.geeksforgeeks.org/problems/substrings-of-length-k-with-k-1-distinct-elements/1)  
**Problem ID:** `706291`  
**Slug:** `substrings-of-length-k-with-k-1-distinct-elements`  
**Accepted Submission Date:** `2026-11-29 11:40:11`  

---

## Problem Statement

Given a string s consisting only lowercase alphabets and an integer k. Find the count of all substrings of length k which have exactly k-1 distinct characters.

Examples:

```
Input: s = "abcc", k = 2
Output: 1
Explanation: Possible substring of length k = 2 are,
ab : 2 distinct characters
bc : 2 distinct characters
cc : 1 distinct characters
Only one valid substring so, count is equal to 1.
```

```
Input: "aabab", k = 3
Output: 3
Explanation: Possible substring of length k = 3 are, 
aab : 2 distinct charcters
aba : 2 distinct characters
bab : 2 distinct characters
All these substring are valid so, the total count is equal to 3.
```
Constrains:
1 <= s.size() <= 105
2 <= k <= 27

---

## Solution & Approach

### Approach Explanation

Fixed-Size Sliding Window with Character Frequency:
1. Maintain a frequency array of size 26 and `distinct` counter.
2. Iterate `right` across string, adding character and updating distinct count.
3. When window size exceeds `k`, remove character at `left` and advance `left`.
4. Whenever window size equals `k` and `distinct == k - 1`, increment count.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int substrCount(String s, int k) {

        int n = s.length();

        int[] freq = new int[26];

        int left = 0;
        int distinct = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {

            // Add current character
            int index = s.charAt(right) - 'a';

            freq[index]++;

            if (freq[index] == 1) {
                distinct++;
            }

            // Maintain window size k
            if (right - left + 1 > k) {

                int leftIndex = s.charAt(left) - 'a';

                freq[leftIndex]--;

                if (freq[leftIndex] == 0) {
                    distinct--;
                }

                left++;
            }

            // Check exactly k characters and k-1 distinct
            if (right - left + 1 == k && distinct == k - 1) {
                count++;
            }
        }

        return count;
    }
}
```
