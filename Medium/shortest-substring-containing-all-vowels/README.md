# Shortest Substring Containing all Vowels

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/shortest-substring-containing-all-vowels/1](https://www.geeksforgeeks.org/problems/shortest-substring-containing-all-vowels/1)  
**Problem ID:** `899400`  
**Slug:** `shortest-substring-containing-all-vowels`  
**Accepted Submission Date:** `2026-11-29 11:17:36`  

---

## Problem Statement

You are given two strings, s1 and s2, where s1 contains distinct lowercase vowels (a, e, i, o, u), and s2 contains lowercase English letters. Your task is to find the length of the shortest contiguous substring within s2 that contains all the vowels present in s1 at least once, in any order.

Note: If there is no such substring in s2, return -1.

Examples:

```
Input: s1 = "ae", s2 = "acbaudeq"
Output: 4
Explanation: The shortest substring of "acbaudeq" that contains both vowels 'a' and 'e' from s1 = "ae" is "aude", which has length 4.
```

```
Input: s1 = "iou", s2 = "iuixoiu"
Output: 3
Explanation: The shortest substring of "iuixoiu" that contains all vowels 'i', 'o', and 'u' from s1 = "iou" is "oiu", which has length 3.
```

```
Input: s1 = "aeiou", s2 = "uoiee"
Output: -1
Explanation: The string s2 = "uoiee" is missing the vowel 'a' from s1 = "aeiou", so no substring can contain all required vowels, and the answer is -1.
```

---

## Solution & Approach

### Approach Explanation

Sliding Window with Frequency Map:
1. Record required vowels from `s1` into a boolean/frequency array `required`.
2. Use two pointers `left` and `right` over `s2` to maintain a dynamic sliding window.
3. Expand `right`, adding characters to `window`; increment `formed` whenever a required vowel count reaches 1.
4. When `formed == requiredCount` (all target vowels present), record the window length and shrink from `left` while maintaining feasibility.
5. Return minimum window length found, or -1 if no valid window exists.

### Complexity Analysis
- **Time Complexity:** O(|s1| + |s2|)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    public int substrWithVowels(String s1, String s2) {

        int[] required = new int[26];

        for (char ch : s1.toCharArray()) {
            required[ch - 'a'] = 1;
        }

        int[] window = new int[26];

        int requiredCount = s1.length();
        int formed = 0;

        int left = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < s2.length(); right++) {

            char ch = s2.charAt(right);
            int index = ch - 'a';

            if (required[index] == 1) {
                window[index]++;

                if (window[index] == 1) {
                    formed++;
                }
            }

            while (formed == requiredCount) {

                minLength = Math.min(minLength, right - left + 1);

                char leftChar = s2.charAt(left);
                int leftIndex = leftChar - 'a';

                if (required[leftIndex] == 1) {
                    window[leftIndex]--;

                    if (window[leftIndex] == 0) {
                        formed--;
                    }
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? -1 : minLength;
    }
}
```
