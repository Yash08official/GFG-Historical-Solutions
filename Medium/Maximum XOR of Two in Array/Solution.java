
import java.util.*;

class Solution {
    public int maxXor(int[] arr) {

        int maxXor = 0;
        int mask = 0;

        for (int bit = 20; bit >= 0; bit--) {

            mask |= (1 << bit);

            HashSet<Integer> set = new HashSet<>();

            for (int num : arr) {
                set.add(num & mask);
            }

            int candidate = maxXor | (1 << bit);

            for (int prefix : set) {
                if (set.contains(prefix ^ candidate)) {
                    maxXor = candidate;
                    break;
                }
            }
        }

        return maxXor;
    }
}
