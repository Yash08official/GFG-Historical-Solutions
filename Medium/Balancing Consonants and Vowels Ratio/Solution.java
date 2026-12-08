
import java.util.*;

class Solution {
    public int countBalanced(String[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        // Empty prefix
        map.put(0, 1);

        for (String str : arr) {

            int difference = 0;

            // Calculate vowels - consonants
            for (char ch : str.toCharArray()) {

                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {
                    difference++;
                } else {
                    difference--;
                }
            }

            prefixSum += difference;

            // Previous same prefix means balanced subarray
            count += map.getOrDefault(prefixSum, 0);

            // Store current prefix sum
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}
