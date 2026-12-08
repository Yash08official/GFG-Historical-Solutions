
import java.util.*;

class Solution {
    public ArrayList<Integer> subArraySum(int[] arr, long k) {

        HashMap<Long, Integer> map = new HashMap<>();

        long prefixSum = 0;

        int bestStart = Integer.MAX_VALUE;
        int bestEnd = -1;

        for (int i = 0; i < arr.length; i++) {

            prefixSum += arr[i];

            // Check subarray starting from index 0
            if (prefixSum == k) {
                if (0 < bestStart) {
                    bestStart = 0;
                    bestEnd = i;
                }
            }

            // Find a previous prefix sum
            long required = prefixSum - k;

            if (map.containsKey(required)) {

                int start = map.get(required) + 1;

                if (start < bestStart) {
                    bestStart = start;
                    bestEnd = i;
                }
            }

            // Store only the first occurrence
            map.putIfAbsent(prefixSum, i);
        }

        ArrayList<Integer> result = new ArrayList<>();

        if (bestEnd == -1) {
            result.add(-1);
            result.add(-1);
        } else {
            result.add(bestStart);
            result.add(bestEnd);
        }

        return result;
    }
}
