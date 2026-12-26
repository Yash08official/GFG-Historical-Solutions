
import java.util.*;

class Solution {
    public ArrayList<Integer> topKFreq(int[] arr, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        // Count frequency
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Store distinct elements
        ArrayList<Integer> list = new ArrayList<>(freq.keySet());

        // Sort by frequency descending,
        // then by element value descending
        list.sort((a, b) -> {
            int frequencyCompare =
                Integer.compare(freq.get(b), freq.get(a));

            if (frequencyCompare != 0) {
                return frequencyCompare;
            }

            return Integer.compare(b, a);
        });

        // Collect top k elements
        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            result.add(list.get(i));
        }

        return result;
    }
}
