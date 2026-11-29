# Three Sum

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/three-sum/1](https://www.geeksforgeeks.org/problems/three-sum/1)  
**Problem ID:** `871687`  
**Slug:** `three-sum`  
**Accepted Submission Date:** `2026-11-29 11:22:34`  

---

## Problem Statement

Given an integer array arr, return all the unique triplets [arr[i], arr[j], arr[k]] such that i != j, i != k, and j != k, and arr[i] + arr[j] + arr[k] == 0.

Note: The triplets must be returned in sorted order, the solution vector should also be sorted, and the answer must not contain any duplicate triplets.

Examples:

```
Input: arr = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]
Explanation: arr[0] + arr[1] + arr[2] = (-1) + 0 + 1 = 0.
arr[1] + arr[2] + arr[4] = 0 + 1 + (-1) = 0.
arr[0] + arr[3] + arr[4] = (-1) + 2 + (-1) = 0.
The distinct triplets are [-1,0,1] and [-1,-1,2].

```

```
Input: arr = [0,0,0]
Output: [[0,0,0]]
Explanation: The only possible triplet sums up to 0.
```

Constraints:
3 <= arr.length <= 3000
-105 <= arr[i] <= 105

---

## Solution & Approach

### Approach Explanation

Sorting and Two-Pointer Traversal:
1. Sort array `arr` in ascending order.
2. Iterate index `i` from 0 to n - 3, skipping duplicate values for `arr[i]`.
3. For each `i`, set `left = i + 1` and `right = n - 1` to find pairs whose sum equals `-arr[i]`.
4. When a triplet is found (`sum == 0`), add to results and skip all consecutive duplicate values for both `left` and `right`.
5. If `sum < 0`, advance `left`; if `sum > 0`, decrement `right`.

### Complexity Analysis
- **Time Complexity:** O(n^2)
- **Auxiliary Space:** O(1)

---

## Source Code

```java
import java.util.*;

class Solution {
    public static ArrayList<ArrayList<Integer>> triplets(int[] arr) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);

        int n = arr.length;

        for (int i = 0; i < n - 2; i++) {

            // Skip duplicate first elements
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                if (sum == 0) {

                    ArrayList<Integer> triplet = new ArrayList<>();

                    triplet.add(arr[i]);
                    triplet.add(arr[left]);
                    triplet.add(arr[right]);

                    result.add(triplet);

                    left++;
                    right--;

                    // Skip duplicate left values
                    while (left < right && arr[left] == arr[left - 1]) {
                        left++;
                    }

                    // Skip duplicate right values
                    while (left < right && arr[right] == arr[right + 1]) {
                        right--;
                    }
                }
                else if (sum < 0) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

        return result;
    }
}
```
