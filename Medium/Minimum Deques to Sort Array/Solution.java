
import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        if (n <= 1) {
            return n;
        }

        // Store original indices
        Integer[] pos = new Integer[n];

        for (int i = 0; i < n; i++) {
            pos[i] = i;
        }

        // Sort indices according to their array values
        Arrays.sort(pos, (a, b) -> Integer.compare(arr[a], arr[b]));

        int ans = 1;

        // Count local peaks
        for (int i = 1; i < n - 1; i++) {
            if (pos[i] > pos[i - 1] && pos[i] > pos[i + 1]) {
                ans++;
            }
        }

        return ans;
    }
}
