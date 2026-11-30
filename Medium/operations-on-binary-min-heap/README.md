# Binary Heap Operations

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/operations-on-binary-min-heap/1](https://www.geeksforgeeks.org/problems/operations-on-binary-min-heap/1)  
**Problem ID:** `700240`  
**Slug:** `operations-on-binary-min-heap`  
**Accepted Submission Date:** `2026-11-30 13:25:35`  

---

## Problem Statement

Given an initially empty Binary Min Heap and a list of queries. Process each query by performing the corresponding heap operation.

The queries are of the following types:

[1, x]: Insert the value x into the Binary Min Heap.[2, x]: Delete the element present at index x in the current Binary Min Heap. If the index is invalid, ignore the query.[3]: Remove and return the minimum element from the Binary Min Heap. If the heap is empty, return -1.Implement the following methods:

insertKey(x): Inserts x into the Binary Min Heap.deleteKey(i): Deletes the element at index i from the Binary Min Heap.extractMin(): Removes and returns the minimum element from the Binary Min Heap, or -1 if the heap is empty.The driver code will invoke these methods according to the given queries.

Examples :

```
Input: queries[][] = [[1, 4], [1, 2], [3], [1, 6], [2, 0], [3], [3]]
Output: [2, 6, -1]
Explanation:
- Initially, the Min Heap is empty.
- Insert 4. The heap contains 4.
- Insert 2. The heap is rearranged to satisfy the Min Heap property, with 2 at the root.
- Extract the minimum element. The value 2 is removed and printed.
- Insert 6. The heap contains 4 and 6.
- Delete the element at index 0. The value 4 is removed, leaving only 6 in the heap.
- Extract the minimum element. The value 6 is removed and printed.
- Extract the minimum element again. Since the heap is empty, -1 is returned.

```

```
Input: queries[][] = [[1, 8], [1, 9], [2, 1], [3], [3]]
Output: [8, -1]
Explanation:
- Initially, the Min Heap is empty.
- Insert 8. The heap contains 8.
- Insert 9. The heap contains 8 and 9.
- Delete the element at index 1. The value 9 is removed, leaving only 8 in the heap.
- Extract the minimum element. The value 8 is removed and printed.
- Extract the minimum element again. Since the heap is empty, -1 is returned.
```

---

## Solution & Approach

### Approach Explanation

Array-Based Binary Min-Heap:
1. Represent binary heap as an array where for node at index `i`, left child is `2*i + 1`, right child is `2*i + 2`, and parent is `(i - 1) / 2`.
2. `insertKey(k)`: append element at index `heap_size` and bubble up using `decreaseKey`.
3. `extractMin()`: save root `harr[0]`, replace with last element `harr[heap_size - 1]`, decrement `heap_size`, and restore heap downward using `MinHeapify(0)`.
4. `deleteKey(i)`: decrease key at index `i` to `Integer.MIN_VALUE`, bubbling to root, then call `extractMin()`.
5. `decreaseKey(i, new_val)`: update `harr[i]` and bubble up while smaller than parent.
6. `MinHeapify(i)`: compare node with left and right children, swap with smallest child if necessary, and recurse downward.

### Complexity Analysis
- **Time Complexity:**
  - `insertKey`: O(log n)
  - `extractMin`: O(log n)
  - `deleteKey`: O(log n)
  - `decreaseKey`: O(log n)
  - `MinHeapify`: O(log n)
- **Auxiliary Space:** O(capacity)

---

## Source Code

```java
class MinHeap {
    int[] harr;
    int capacity;
    int heap_size;

    MinHeap(int cap) {
        heap_size = 0;
        capacity = cap;
        harr = new int[cap];
    }

    int parent(int i) {
        return (i - 1) / 2;
    }

    int left(int i) {
        return (2 * i + 1);
    }

    int right(int i) {
        return (2 * i + 2);
    }

    // Insert a new element
    void insertKey(int k) {

        if (heap_size == capacity) {
            return;
        }

        harr[heap_size] = k;
        heap_size++;

        // Move the inserted element upward if needed
        decreaseKey(heap_size - 1, k);
    }

    // Remove and return the minimum element
    int extractMin() {

        if (heap_size <= 0) {
            return -1;
        }

        if (heap_size == 1) {
            heap_size--;
            return harr[0];
        }

        int root = harr[0];

        // Move the last element to the root
        harr[0] = harr[heap_size - 1];
        heap_size--;

        // Restore Min Heap property
        MinHeapify(0);

        return root;
    }

    // Delete element at index i
    void deleteKey(int i) {

        // Ignore invalid indexes
        if (i < 0 || i >= heap_size) {
            return;
        }

        // Make the selected element the minimum
        decreaseKey(i, Integer.MIN_VALUE);

        // Remove it from the root
        extractMin();
    }

    // Decrease value at index i and move it upward
    void decreaseKey(int i, int new_val) {

        harr[i] = new_val;

        while (i != 0 && harr[parent(i)] > harr[i]) {

            int temp = harr[i];
            harr[i] = harr[parent(i)];
            harr[parent(i)] = temp;

            i = parent(i);
        }
    }

    // Restore Min Heap property downward
    void MinHeapify(int i) {

        int l = left(i);
        int r = right(i);
        int smallest = i;

        if (l < heap_size && harr[l] < harr[smallest]) {
            smallest = l;
        }

        if (r < heap_size && harr[r] < harr[smallest]) {
            smallest = r;
        }

        if (smallest != i) {

            int temp = harr[i];
            harr[i] = harr[smallest];
            harr[smallest] = temp;

            MinHeapify(smallest);
        }
    }
}
```
