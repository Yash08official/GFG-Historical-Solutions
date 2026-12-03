
import java.util.*;

class Solution {
    public boolean isPossible(int[] arr, int k) {

        HashMap<Integer, PriorityQueue<Integer>> map = new HashMap<>();

        for (int num : arr) {

            // Check if any subsequence ends with num - 1
            int prev = num - 1;

            if (map.containsKey(prev) && !map.get(prev).isEmpty()) {

                // Get the shortest subsequence
                int length = map.get(prev).poll();

                // Remove the key if its heap becomes empty
                if (map.get(prev).isEmpty()) {
                    map.remove(prev);
                }

                // Extend the subsequence with current number
                map.putIfAbsent(num, new PriorityQueue<>());
                map.get(num).add(length + 1);

            } else {

                // Start a new subsequence
                map.putIfAbsent(num, new PriorityQueue<>());
                map.get(num).add(1);
            }
        }

        // Every subsequence must have length at least k
        for (PriorityQueue<Integer> lengths : map.values()) {
            if (lengths.peek() < k) {
                return false;
            }
        }

        return true;
    }
}
