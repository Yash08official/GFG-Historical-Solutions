
import java.util.*;

class Solution {
    public int minValue(String s, int k) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Max Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            Collections.reverseOrder()
        );

        // Add non-zero frequencies
        for (int f : freq) {
            if (f > 0) {
                pq.add(f);
            }
        }

        // Remove exactly k characters
        while (k > 0 && !pq.isEmpty()) {

            int highest = pq.poll();

            highest--;

            if (highest > 0) {
                pq.add(highest);
            }

            k--;
        }

        // Calculate minimum value
        int result = 0;

        while (!pq.isEmpty()) {
            int f = pq.poll();
            result += f * f;
        }

        return result;
    }
}
