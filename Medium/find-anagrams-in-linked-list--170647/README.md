# Anagrams in Linked List

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/find-anagrams-in-linked-list--170647/1](https://www.geeksforgeeks.org/problems/find-anagrams-in-linked-list--170647/1)  
**Problem ID:** `714140`  
**Slug:** `find-anagrams-in-linked-list--170647`  
**Accepted Submission Date:** `2026-11-29 11:30:20`  

---

## Problem Statement

Given the head of a character linked list and a string str, return all non-overlapping anagrams of str present in the linked list.

If multiple anagrams overlap, choose the leftmost one. Return an empty array if no anagram exists.

Examples:

```
Input: head: a -> b -> c -> a -> d -> b -> c -> a, str = bac

Output: [a -> b -> c, b -> c -> a]
Explanation: In the given linked list, there are three anagrams: 

But in 1 and 2, a -> b -> c and b -> c-> a are ovelapping. So we take a -> b -> c as it comes first from left.So the output is: [a -> b -> c, b -> c -> a]
 

```

```
Input: Linked list: a -> b -> d -> c -> a, str = bac
 
Output: -1 
Explanation: There is no anagrams, so the output is -1
```

Constraints:
1 <= size of linked list <= 106
'a' <= node->data <= 'z'

---

## Solution & Approach

### Approach Explanation

Sliding Window with Node Queue:
1. Precompute target character frequencies of `str` into array `required` of size 26.
2. Traverse linked list while maintaining a queue of nodes in current window of length `m = |str|`.
3. When queue reaches length `m`, compare `window` frequency array with `required`.
4. If match is found, build a new linked list copy of nodes in queue, add to results, and reset the queue and window to avoid overlaps.
5. Otherwise, dequeue leftmost node and decrement its frequency before continuing.

### Complexity Analysis
- **Time Complexity:** O(N * 26) = O(N)
- **Auxiliary Space:** O(m)

---

## Source Code

```java
import java.util.*;

class Solution {
    public ArrayList<Node> findAnagrams(Node head, String str) {

        ArrayList<Node> result = new ArrayList<>();

        int m = str.length();

        int[] required = new int[26];
        int[] window = new int[26];

        for (char ch : str.toCharArray()) {
            required[ch - 'a']++;
        }

        Queue<Node> queue = new LinkedList<>();

        Node current = head;

        while (current != null) {

            queue.add(current);
            window[current.data - 'a']++;

            if (queue.size() == m) {

                if (Arrays.equals(window, required)) {

                    // Create a separate linked list
                    Node newHead = null;
                    Node tail = null;

                    for (Node node : queue) {

                        Node newNode = new Node(node.data);

                        if (newHead == null) {
                            newHead = newNode;
                            tail = newNode;
                        } else {
                            tail.next = newNode;
                            tail = newNode;
                        }
                    }

                    result.add(newHead);

                    // Clear the window to avoid overlapping
                    queue.clear();
                    Arrays.fill(window, 0);

                } else {

                    // Remove the leftmost character
                    Node removed = queue.poll();
                    window[removed.data - 'a']--;
                }
            }

            current = current.next;
        }

        return result;
    }
}
```
