
import java.util.*;

class Solution {
    public ArrayList<Long> uniqueSize(int n, int d, long[][] arr) {
        long[] length = new long[n + 1];

        HashMap<Long, Integer> freq = new HashMap<>();

        // Initially, all nodes have length 0
        freq.put(0L, n);

        ArrayList<Long> ans = new ArrayList<>();

        for (int i = 0; i < d; i++) {
            int node = (int) arr[i][0];
            long increase = arr[i][1];

            // Remove the old length frequency
            long oldLength = length[node];
            int count = freq.get(oldLength);

            if (count == 1) {
                freq.remove(oldLength);
            } else {
                freq.put(oldLength, count - 1);
            }

            // Update the node's length
            long newLength = oldLength + increase;
            length[node] = newLength;

            // Add the new length frequency
            freq.put(newLength, freq.getOrDefault(newLength, 0) + 1);

            // Number of distinct lengths
            ans.add((long) freq.size());
        }

        return ans;
    }
}
