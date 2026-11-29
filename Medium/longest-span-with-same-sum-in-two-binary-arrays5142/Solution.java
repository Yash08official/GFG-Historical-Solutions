import java.util.*;

class Solution {
    public int equalSumSpan(int[] a1, int[] a2) {

        int n = a1.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        int diff = 0;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            diff += a1[i] - a2[i];

            // Difference is zero from index 0
            if (diff == 0) {
                maxLength = i + 1;
            }

            // Difference appeared before
            else if (map.containsKey(diff)) {

                int length = i - map.get(diff);

                maxLength = Math.max(maxLength, length);
            }

            // Store only the first occurrence
            else {
                map.put(diff, i);
            }
        }

        return maxLength;
    }
}
