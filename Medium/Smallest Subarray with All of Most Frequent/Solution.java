
import java.util.*;

class Solution {
    public List<Integer> smallestSubseg(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> first = new HashMap<>();

        int maxFreq = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];

            first.putIfAbsent(num, i);

            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);

            int start = first.get(num);
            int len = i - start + 1;

            if (count > maxFreq) {
                maxFreq = count;
                bestStart = start;
                bestLen = len;
            } else if (count == maxFreq) {
                if (len < bestLen ||
                    (len == bestLen && start < bestStart)) {

                    bestStart = start;
                    bestLen = len;
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = bestStart; i < bestStart + bestLen; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}
