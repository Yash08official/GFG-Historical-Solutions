
import java.util.*;

class Solution {
    ArrayList<Integer> findSurpasser(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        int[] bit = new int[n + 1];

        ArrayList<Integer> result =
            new ArrayList<>(Collections.nCopies(n, 0));

        int processed = 0;

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Find compressed rank
            int rank = Arrays.binarySearch(sorted, arr[i]) + 1;

            // Count elements smaller than or equal to arr[i]
            int smallerOrEqual = query(bit, rank);

            // Count strictly greater elements
            result.set(i, processed - smallerOrEqual);

            // Update Fenwick Tree
            update(bit, rank);

            processed++;
        }

        return result;
    }

    private void update(int[] bit, int index) {
        while (index < bit.length) {
            bit[index]++;
            index += index & -index;
        }
    }

    private int query(int[] bit, int index) {
        int sum = 0;

        while (index > 0) {
            sum += bit[index];
            index -= index & -index;
        }

        return sum;
    }
}
