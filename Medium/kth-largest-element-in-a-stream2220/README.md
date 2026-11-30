# Kth Largest in Stream

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/kth-largest-element-in-a-stream2220/1](https://www.geeksforgeeks.org/problems/kth-largest-element-in-a-stream2220/1)  
**Problem ID:** `705476`  
**Slug:** `kth-largest-element-in-a-stream2220`  
**Accepted Submission Date:** `2026-11-30 13:26:57`  

---

## Problem Statement

Given an input stream arr[] and a number k. Find the Kth largest element (not Kth largest unique element) after insertion of each element in the stream. 

If the Kth largest element doesn't exist, then answer will be -1 for that insertion.  

Return a list of same size as arr[] where each element represents the Kth largest value after the corresponding insertion.

Examples :

```
Input: arr[] = [1, 2, 3, 4, 5, 6], k = 4
Output: [-1, -1, -1, 1, 2, 3]
Explanation: 
After 1, the steam is [1]. The 4th largest does not exist. Output is -1.
After 2, the stream is [1, 2]. The 4th largest does not exist. Output is -1.
After 3, the stream is [1, 2, 3]. The 4th largest does not exist. Output is -1.
After 4, the stream is [1, 2, 3, 4]. The 4th largest is 1.
After 5, the stream is [1, 2, 3, 4, 5]. The 4th largest is 2.
After 6, the stream is [1, 2, 3, 4, 5, 6]. The 4th largest is 3.
```

```
Input: arr[] = [3, 2, 1, 3, 3], k = 2
Output: [-1, 2, 2, 3, 3]
Explanation: 
After 3, the steam is [3]. Tthe 2nd largest does not exist. Output is -1.
After 2, the stream is [3, 2]. The 2nd largest is 2.
After 1, the stream is [3, 2, 1]. The 2nd largest is 2.
After 3, the stream is [3, 2, 1, 3]. The 2nd largest is 3.
After 3, the stream is [3, 2, 1, 3, 3]. The 2nd largest is 3.
```
Constraints:
1 <= k <= n <= 105
1 <= arr[i] <= 105

---

## Solution & Approach

### Approach Explanation

Min-Heap of Fixed Size K:
1. Maintain a Min-Heap PriorityQueue of size at most `k`.
2. For each incoming number `num` in the stream, insert `num` into the heap.
3. If the heap size exceeds `k`, remove the minimum element using `poll()`, ensuring the heap always holds the top `k` largest elements seen so far.
4. If heap size is less than `k`, return -1; otherwise, return `pq.peek()`, which is the kth largest element.

### Complexity Analysis
- **Time Complexity:** O(n log k)
- **Auxiliary Space:** O(k)

---

## Source Code

```java
import java.util.*;

class Solution {
    static ArrayList<Integer> kthLargest(int[] arr, int k) {

        ArrayList<Integer> result = new ArrayList<>();

        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : arr) {

            // Insert current element
            pq.add(num);

            // Maintain heap size at most k
            if (pq.size() > k) {
                pq.poll();
            }

            // Kth largest exists only when heap has k elements
            if (pq.size() < k) {
                result.add(-1);
            } else {
                result.add(pq.peek());
            }
        }

        return result;
    }
}
```
