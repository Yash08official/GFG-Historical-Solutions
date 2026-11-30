# Merge k Sorted Arrays

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/merge-k-sorted-arrays/1](https://www.geeksforgeeks.org/problems/merge-k-sorted-arrays/1)  
**Problem ID:** `700450`  
**Slug:** `merge-k-sorted-arrays`  
**Accepted Submission Date:** `2026-11-30 13:22:25`  

---

## Problem Statement

Given a 2D matrix mat[][] of size n x m. Each row in the matrix is sorted in non-decreasing order, merge all the rows and return a single sorted array that contains all the elements of the matrix.

Examples : 

```
Input: mat[][] = [[1, 3, 5, 7], [2, 4, 6, 8], [0, 9, 10, 11]]

Output: [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11]
Explanation: Merging all elements from the 3 sorted arrays and sorting them results in: [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11].
```

```
Input: mat[][] = [[1, 2, 3, 4], [2, 2, 3, 4], [5, 5, 6, 6], [7, 8, 9, 9]]

Output: [1, 2, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 8, 9, 9] 
Explanation: Merging all elements from the 4 sorted arrays and sorting them results in:[1, 2, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 8, 9, 9]
```

Constraints:
1 <= n * m <= 105
0 <= mat[i][j] <= 106

---

## Solution & Approach

### Approach Explanation

Min-Heap (K-Way Merge):
1. Initialize a Min-Heap PriorityQueue storing triplets `{value, rowIndex, colIndex}` sorted by `value`.
2. Insert the first element of each of the `k` rows into the Min-Heap.
3. While the heap is not empty, poll the minimum element, append `value` to the result list, and if `colIndex + 1 < mat[rowIndex].length`, push the next element from the same row `{mat[row][col + 1], row, col + 1}` into the heap.
4. Return the merged sorted list.

### Complexity Analysis
- **Time Complexity:** O(N * log k), where N = n * m
- **Auxiliary Space:** O(k)

---

## Source Code

```java
import java.util.*;

class Solution {

    public ArrayList<Integer> mergeArrays(int[][] mat) {

        ArrayList<Integer> result = new ArrayList<>();

        // Min Heap based on element value
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int n = mat.length;

        // Insert the first element of every row
        for (int i = 0; i < n; i++) {
            if (mat[i].length > 0) {
                pq.add(new int[]{mat[i][0], i, 0});
            }
        }

        // Process elements until the heap becomes empty
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int value = current[0];
            int row = current[1];
            int col = current[2];

            // Add smallest element to result
            result.add(value);

            // Insert the next element from the same row
            if (col + 1 < mat[row].length) {

                pq.add(new int[]{
                    mat[row][col + 1],
                    row,
                    col + 1
                });
            }
        }

        return result;
    }
}
```
