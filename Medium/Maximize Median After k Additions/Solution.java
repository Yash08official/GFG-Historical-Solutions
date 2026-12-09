
import java.util.*;

class Solution {

    int maximizeMedian(int[] arr, int k) {

        Arrays.sort(arr);

        int n = arr.length;
        int mid = n / 2;

        long low, high;

        if (n % 2 == 1) {
            low = arr[mid];
        } else {
            low = ((long) arr[mid - 1] + arr[mid]) / 2;
        }

        high = (long) arr[n - 1] + k;

        long answer = low;

        while (low <= high) {

            long target = low + (high - low) / 2;

            if (canMake(arr, k, target)) {
                answer = target;
                low = target + 1;
            } else {
                high = target - 1;
            }
        }

        return (int) answer;
    }

    boolean canMake(int[] arr, int k, long target) {

        int n = arr.length;
        int mid = n / 2;

        // Odd-sized array
        if (n % 2 == 1) {

            long cost = 0;

            for (int i = mid; i < n; i++) {
                cost += Math.max(0L, target - arr[i]);

                if (cost > k) {
                    return false;
                }
            }

            return true;
        }

        // Even-sized array
        long x = arr[mid - 1];

        // Find the optimal value for the lower middle element.
        // Cost is convex, so binary search its minimum.
        long left = x;
        long right = target;

        while (left < right) {

            long candidate = left + (right - left) / 2;

            long requiredUpper = 2L * target - candidate;

            int count = lowerBound(
                arr, mid, n, requiredUpper
            ) - mid;

            if (count <= 1) {
                right = candidate;
            } else {
                left = candidate + 1;
            }
        }

        // Check the minimum-cost candidate and its previous value.
        long minCost = Long.MAX_VALUE;

        minCost = Math.min(
            minCost,
            calculateCost(arr, mid, x, target, left)
        );

        if (left > x) {
            minCost = Math.min(
                minCost,
                calculateCost(arr, mid, x, target, left - 1)
            );
        }

        return minCost <= k;
    }

    long calculateCost(
        int[] arr, int mid, long original,
        long target, long newLower
    ) {

        long upperTarget = 2L * target - newLower;

        long cost = newLower - original;

        for (int i = mid; i < arr.length; i++) {

            if (arr[i] < upperTarget) {
                cost += upperTarget - arr[i];
            }
        }

        return cost;
    }

    int lowerBound(int[] arr, int low, int high, long value) {

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < value) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
