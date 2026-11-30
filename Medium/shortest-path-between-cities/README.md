# Shortest Path in Hierarchical Arrangement

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/shortest-path-between-cities/1](https://www.geeksforgeeks.org/problems/shortest-path-between-cities/1)  
**Problem ID:** `705791`  
**Slug:** `shortest-path-between-cities`  
**Accepted Submission Date:** `2026-11-30 11:03:32`  

---

## Problem Statement

In a special city, houses are arranged in a hierarchical manner. Starting from house 1, every house is connected to two new houses. For example:

1 is connected to 2 and 3
2 is connected to 4 and 5
3 is connected to 6 and 7
and so on.

Given two house numbers x and y, determine the length of the shortest path between them.

Examples:

```
Input: x = 2, y = 6
Output: 3
Explanation: The shortest path between 2 and 6 is: 2 -> 1 -> 3 -> 6. Since this path consists of 3 edges, the answer is 3.

```

```
Input: x = 8, y = 10
Output: 4
Explanation: The shortest path between 8 and 10 is: 8 -> 4 -> 2 -> 5 -> 10. Since this path consists of 4 edges, the answer is 4.
```

Constraints: 
1 <= x, y <= 109

---

## Solution & Approach

### Approach Explanation

Lowest Common Ancestor (LCA) via Repeated Halving:
1. The hierarchical city arrangement represents a complete binary tree where the parent of node `k` is `floor(k / 2)`.
2. The shortest path between nodes `x` and `y` goes through their Lowest Common Ancestor (LCA).
3. While `x != y`, iteratively divide the larger number by 2 (`x = x / 2` or `y = y / 2`) and increment edge count `distance`.
4. When `x == y`, the LCA is reached; return total `distance`.

### Complexity Analysis
- **Time Complexity:** O(log x + log y)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
class Solution {
    int shortestPath(int x, int y) {
        int distance = 0;

        while (x != y) {

            if (x > y) {
                x = x / 2;
            } else {
                y = y / 2;
            }

            distance++;
        }

        return distance;
    }
}
```
