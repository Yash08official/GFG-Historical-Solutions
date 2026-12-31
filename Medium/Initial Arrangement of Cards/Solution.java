
import java.util.*;

class Solution {

    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];

        // Initially, every position is available
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }

        int[] ans = new int[n];

        // Starting rank in the circular order
        int start = 0;

        for (int k = 1; k <= n; k++) {

            int remaining = n - k + 1;

            // Position of the card removed at this step
            int target = (start + k % remaining) % remaining;

            // Find the corresponding original array position
            int pos = findKth(bit, n, target + 1);

            ans[pos - 1] = k;

            // Remove this position from available positions
            update(bit, n, pos, -1);

            // Update the starting rank
            if (remaining > 1) {
                start = target % (remaining - 1);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int num : ans) {
            result.add(num);
        }

        return result;
    }

    // Update Fenwick Tree
    private void update(int[] bit, int n, int index, int value) {
        while (index <= n) {
            bit[index] += value;
            index += index & -index;
        }
    }

    // Find the position of the k-th available element
    private int findKth(int[] bit, int n, int k) {
        int index = 0;

        int step = Integer.highestOneBit(n);

        while (step > 0) {
            int next = index + step;

            if (next <= n && bit[next] < k) {
                index = next;
                k -= bit[next];
            }

            step >>= 1;
        }

        return index + 1;
    }
}
