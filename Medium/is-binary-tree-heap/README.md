# Is Binary Tree Heap

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/is-binary-tree-heap/1](https://www.geeksforgeeks.org/problems/is-binary-tree-heap/1)  
**Problem ID:** `700311`  
**Slug:** `is-binary-tree-heap`  
**Accepted Submission Date:** `2026-11-30 13:19:03`  

---

## Problem Statement

You are given the root of a binary tree, and the task is to determine whether it satisfies the properties of a max-heap.

A binary tree is considered a max-heap if it satisfies the following conditions:

Completeness: Every level of the tree, except possibly the last, is completely filled, and all nodes are as far left as possible.Max-Heap Property: The value of each node is greater than or equal to the values of its children.Examples:

```
Input: root = [97, 46, 37, 12, 3, 7, 31, 6, 9]
 
Output: true
Explanation: The tree is complete and satisfies the max-heap property.

```

```
Input: root = [97, 46, 37, 12, 3, 7, 31, N, N, 2, 4]
 
Output: false
Explanation: The tree is not complete and does not follow the Max-Heap Property, hence it is not a max-heap.
```

---

## Solution & Approach

### Approach Explanation

Breadth-First Search (Level-Order Traversal):
1. Traverse the tree using a queue in level-order.
2. Maintain a boolean flag `missingChild` initialized to false.
3. For each visited node:
   - If a left child exists, verify the max-heap property (`current.data >= current.left.data`). If `missingChild` was previously set to true, the tree is not complete; return false. Push left child to queue. Otherwise, set `missingChild = true`.
   - If a right child exists, verify the max-heap property (`current.data >= current.right.data`). If `missingChild` was true (or left child was missing), return false. Push right child to queue. Otherwise, set `missingChild = true`.
4. If the queue is exhausted without violation, return true.

### Complexity Analysis
- **Time Complexity:** O(N)
- **Auxiliary Space:** O(N)

---

## Source Code

```java
import java.util.*;

class Solution {
    public boolean isHeap(Node root) {

        if (root == null) {
            return true;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        boolean missingChild = false;

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            // Check left child
            if (current.left != null) {

                // Parent must be >= left child
                if (current.data < current.left.data) {
                    return false;
                }

                // A child cannot appear after a missing child
                if (missingChild) {
                    return false;
                }

                queue.add(current.left);

            } else {
                missingChild = true;
            }

            // Check right child
            if (current.right != null) {

                // Parent must be >= right child
                if (current.data < current.right.data) {
                    return false;
                }

                // Right child cannot exist if left child is missing
                if (missingChild) {
                    return false;
                }

                queue.add(current.right);

            } else {
                missingChild = true;
            }
        }

        return true;
    }
}
```
