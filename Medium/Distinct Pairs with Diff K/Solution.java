
import java.util.*;

class Solution {
    public int countPairs(int[] arr, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        // Count frequency of each element
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int count = 0;

        // Case 1: Difference is zero
        if (k == 0) {
            for (int frequency : freq.values()) {
                if (frequency > 1) {
                    count++;
                }
            }
        } 
        // Case 2: Difference is greater than zero
        else {
            for (int num : freq.keySet()) {
                if (freq.containsKey(num + k)) {
                    count++;
                }
            }
        }

        return count;
    }
}
