
import java.util.*;

class Solution {
    public long findSubarray(int[] arr) {
        HashMap<Long, Integer> map = new HashMap<>();

        long prefixSum = 0;
        long count = 0;

        // Empty prefix
        map.put(0L, 1);

        for (int num : arr) {
            prefixSum += num;

            int frequency = map.getOrDefault(prefixSum, 0);

            count += frequency;

            map.put(prefixSum, frequency + 1);
        }

        return count;
    }
}
