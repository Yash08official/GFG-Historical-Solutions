
import java.util.*;

class Solution {
    public int minimumCoins(int[] arr, int k) {
        int n = arr.length;

        Arrays.sort(arr);

        // Prefix sum
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        long minCoins = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            // Smallest pile that we retain
            int minPile = arr[i];

            // Maximum allowed pile size
            int limit = minPile + k;

            // Find first element greater than limit
            int pos = upperBound(arr, limit);

            // Remove all piles smaller than minPile
            long removeSmaller = prefix[i];

            // Reduce piles greater than limit
            long sumGreater = prefix[n] - prefix[pos];

            long reduceGreater =
                sumGreater - (long) (n - pos) * limit;

            long totalOperations = removeSmaller + reduceGreater;

            minCoins = Math.min(minCoins, totalOperations);
        }

        return (int) minCoins;
    }

    // First index containing a value greater than target
    private int upperBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}
