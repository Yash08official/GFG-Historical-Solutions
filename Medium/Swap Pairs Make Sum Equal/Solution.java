
import java.util.*;

class Solution {
    boolean findSwapValues(int[] a, int[] b) {
        long sumA = 0;
        long sumB = 0;

        for (int num : a) {
            sumA += num;
        }

        for (int num : b) {
            sumB += num;
        }

        long diff = sumA - sumB;

        // Difference must be even
        if (diff % 2 != 0) {
            return false;
        }

        long halfDiff = diff / 2;

        HashSet<Integer> set = new HashSet<>();

        for (int num : b) {
            set.add(num);
        }

        for (int x : a) {
            long y = x - halfDiff;

            if (y >= 1 && y <= 1000 && set.contains((int) y)) {
                return true;
            }
        }

        return false;
    }
}
