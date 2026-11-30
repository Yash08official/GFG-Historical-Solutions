# Maximum Sum Combination

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/maximum-sum-combination/1](https://www.geeksforgeeks.org/problems/maximum-sum-combination/1)  
**Problem ID:** `712393`  
**Slug:** `maximum-sum-combination`  
**Accepted Submission Date:** `2026-11-30 13:23:26`  

---

## Problem Statement

You are given two integer arrays a[] and b[] of equal size. A sum combination is formed by adding one element from a[] and one from b[], using each index pair (i, j) at most once. Return the top k maximum sum combinations, sorted in non-increasing order.

Examples:

```
Input: a[] = [3, 2], b[] = [1, 4], k = 2
Output: [7, 6]
Explanation: Possible sums: 3 + 1 = 4, 3 + 4 = 7, 2 + 1 = 3, 2 + 4 = 6, Top 2 sums are 7 and 6.

```

```
Input: a[] = [1, 4, 2, 3], b[] = [2, 5, 1, 6], k = 3
Output: [10, 9, 9]
Explanation: The top 3 maximum possible sums are : 4 + 6 = 10, 3 + 6 = 9, and 4 + 5 = 9
```

---

## Solution & Approach

### Approach Explanation

Sorting and Max-Heap with Index Pair Tracking:
1. Sort arrays `a` and `b` in descending order.
2. Use a Max-Heap PriorityQueue storing `{sum, i, j}` ordered by `sum`.
3. Push initial pair `{a[0] + b[0], 0, 0}` and record index pair `(0, 0)` in a visited set.
4. For `k` iterations: extract the maximum sum combination, append to `result`, and generate adjacent candidates `(i + 1, j)` and `(i, j + 1)` if within bounds and not previously visited.
5. Return top `k` sums.

### Complexity Analysis
- **Time Complexity:** O(n log n + k log k)
- **Auxiliary Space:** O(k)

---

## Source Code

```java
import java.util.*;

class Solution {

    public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {

        int n = a.length;

        // Step 1: Sort both arrays in descending order
        Arrays.sort(a);
        Arrays.sort(b);

        reverse(a);
        reverse(b);

        // Max Heap: stores {sum, i, j}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(y[0], x[0])
        );

        // Store visited index pairs
        HashSet<Long> visited = new HashSet<>();

        ArrayList<Integer> result = new ArrayList<>();

        // Start with the largest possible sum
        pq.add(new int[]{a[0] + b[0], 0, 0});
        visited.add(0L);

        while (result.size() < k && !pq.isEmpty()) {

            int[] current = pq.poll();

            int sum = current[0];
            int i = current[1];
            int j = current[2];

            // Add maximum sum to result
            result.add(sum);

            // Generate next pair (i + 1, j)
            if (i + 1 < n) {

                long key = (long) (i + 1) * n + j;

                if (visited.add(key)) {
                    pq.add(new int[]{
                        a[i + 1] + b[j],
                        i + 1,
                        j
                    });
                }
            }

            // Generate next pair (i, j + 1)
            if (j + 1 < n) {

                long key = (long) i * n + (j + 1);

                if (visited.add(key)) {
                    pq.add(new int[]{
                        a[i + 1] + b[j],
                        i,
                        j + 1
                    });
                }
            }
        }

        return result;
    }

    // Reverse the sorted array
    private void reverse(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
```
