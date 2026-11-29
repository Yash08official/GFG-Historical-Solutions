# Count Occurences of Anagrams

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1](https://www.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1)  
**Problem ID:** `702781`  
**Slug:** `count-occurences-of-anagrams5839`  
**Accepted Submission Date:** `2026-11-29 11:44:42`  

---

## Problem Statement

Given a word pat and a text txt. Return the count of the occurrences of anagrams of the word in the text.

Example 1:

```
Input: txt = "forxxorfxdofr", pat = "for"
Output: 3
Explanation: for, orf and ofr appears in the txt, hence answer is 3.

```

```
Input: txt = "aabaabaa", pat = "aaba"
Output: 4
Explanation: aaba is present 4 times in txt.

```
Constraints:
1 <= |pat| <= |txt| <= 105
Both strings contain lowercase English letters.

---

## Solution & Approach

### Approach Explanation

Fixed-Size Sliding Window Frequency Matching:
1. Count character frequencies of `pat` of length `m` in `patternFreq` of size 26.
2. Slide a window of length `m` over `txt`, maintaining `windowFreq`.
3. Remove character outside the window (`i >= m`).
4. When window size equals `m`, compare `windowFreq` and `patternFreq` in O(26) = O(1); increment count on match.

### Complexity Analysis
- **Time Complexity:** O(n * 26) = O(n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    int search(String pat, String txt) {
        int n = txt.length();
        int m = pat.length();

        int[] patternFreq = new int[26];
        int[] windowFreq = new int[26];

        // Store character frequencies of pattern
        for (int i = 0; i < m; i++) {
            patternFreq[pat.charAt(i) - 'a']++;
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            // Add the current character
            windowFreq[txt.charAt(i) - 'a']++;

            // Remove the character outside the window
            if (i >= m) {
                windowFreq[txt.charAt(i - m) - 'a']--;
            }

            // Compare frequencies when window size becomes m
            if (i >= m - 1 &&
                java.util.Arrays.equals(patternFreq, windowFreq)) {
                count++;
            }
        }

        return count;
    }
}
```
