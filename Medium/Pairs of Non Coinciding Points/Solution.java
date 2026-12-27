
import java.util.*;

class Solution {
    public int numOfPairs(int[] x, int[] y) {
        HashMap<Integer, Integer> xFreq = new HashMap<>();
        HashMap<Integer, Integer> yFreq = new HashMap<>();
        HashMap<Long, Integer> pointFreq = new HashMap<>();

        long count = 0;

        for (int i = 0; i < x.length; i++) {
            int sameX = xFreq.getOrDefault(x[i], 0);
            int sameY = yFreq.getOrDefault(y[i], 0);

            long key = (((long) x[i]) << 32)
                       | (y[i] & 0xffffffffL);

            int samePoint = pointFreq.getOrDefault(key, 0);

            // Count pairs with same X or Y,
            // excluding coinciding points
            count += (long) sameX + sameY - 2L * samePoint;

            // Update frequencies
            xFreq.put(x[i], sameX + 1);
            yFreq.put(y[i], sameY + 1);
            pointFreq.put(key, samePoint + 1);
        }

        return (int) count;
    }
}
