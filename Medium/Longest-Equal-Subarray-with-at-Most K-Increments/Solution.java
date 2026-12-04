
import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {

        int n = arr.length;
        int left = 0;
        int maxLength = 0;

        long sum = 0;

        // Stores indices in decreasing order of their values
        Deque<Integer> deque = new ArrayDeque<>();

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            // Maintain decreasing order in deque
            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] <= arr[right]) {
                deque.pollLast();
            }

            deque.addLast(right);

            // Calculate required increments
            while (!deque.isEmpty() &&
                   (long) arr[deque.peekFirst()] * (right - left + 1) - sum > k) {

                sum -= arr[left];

                // Remove the outgoing index from deque
                if (deque.peekFirst() == left) {
                    deque.pollFirst();
                }

                left++;
            }

            // Update maximum window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
