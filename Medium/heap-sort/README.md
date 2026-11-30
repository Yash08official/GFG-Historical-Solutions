# Heap Sort

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/heap-sort/1](https://www.geeksforgeeks.org/problems/heap-sort/1)  
**Problem ID:** `700167`  
**Slug:** `heap-sort`  
**Accepted Submission Date:** `2026-11-30 13:20:52`  

---

## Problem Statement

Given an array arr[]. The task is to sort the array elements by Heap Sort.

Examples:

```
Input: arr[] = [4, 1, 3, 9, 7]
Output: [1, 3, 4, 7, 9]
Explanation: After sorting elements using heap sort, elements will be in order as 1, 3, 4, 7, 9.

```

```
Input: arr[] = [10, 9, 8, 7, 6, 5, 4, 3, 2, 1]
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Explanation: After sorting elements using heap sort, elements will be in order as 1, 2, 3, 4, 5, 6, 7, 8, 9, 10.

```

```
Input: arr[] = [2, 1, 5]
Output: [1, 2, 5]
Explanation: After sorting elements using heap sort, elements will be in order as 1, 2, 5.
```

---

## Solution & Approach

### Approach Explanation

In-Place Binary Max-Heap Sort:
1. Build a Max Heap from the input array in-place by calling `heapify` bottom-up from index `n/2 - 1` down to 0 in O(n) time.
2. In the extraction phase, repeatedly swap the root element `arr[0]` (maximum element) with the last element `arr[i]`, reducing the active heap size.
3. Call `heapify(arr, i, 0)` to restore the Max Heap property at the root.
4. Continue until all elements are sorted in ascending order.

### Complexity Analysis
- **Time Complexity:** O(n log n)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {

    public void heapSort(int arr[]) {
        int n = arr.length;

        // Step 1: Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Step 2: Extract elements one by one
        for (int i = n - 1; i > 0; i--) {

            // Move largest element to the end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Restore Max Heap for remaining elements
            heapify(arr, i, 0);
        }
    }

    // Maintains Max Heap property
    void heapify(int arr[], int n, int i) {

        int largest = i;

        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // Check left child
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // Check right child
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // If parent is not the largest, swap
        if (largest != i) {

            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // Heapify the affected subtree
            heapify(arr, n, largest);
        }
    }
}
```
