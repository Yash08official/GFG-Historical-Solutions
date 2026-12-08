
import java.util.*;

class Solution {
    public int countSubarray(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        // Empty prefix sum occurs once
        map.put(0, 1);

        for (int num : arr) {

            // Convert 0 to -1 and 1 to +1
            if (num == 0) {
                prefixSum--;
            } else {
                prefixSum++;
            }

            // Count previous occurrences of this prefix sum
            count += map.getOrDefault(prefixSum, 0);

            // Store current prefix sum
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}
