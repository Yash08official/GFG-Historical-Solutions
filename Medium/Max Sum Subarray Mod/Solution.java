
import java.util.*;

class Solution {
    public int maxSub(List<Integer> arr, int m) {

        TreeSet<Long> set = new TreeSet<>();

        long prefix = 0;
        long maxSum = 0;

        set.add(0L);

        for (int num : arr) {

            prefix = (prefix + num) % m;

            // Case 1: Subarray starting from index 0
            maxSum = Math.max(maxSum, prefix);

            // Case 2: Find smallest previous prefix > current prefix
            Long higher = set.higher(prefix);

            if (higher != null) {
                maxSum = Math.max(maxSum, (prefix - higher + m) % m);
            }

            set.add(prefix);
        }

        return (int) maxSum;
    }
}
