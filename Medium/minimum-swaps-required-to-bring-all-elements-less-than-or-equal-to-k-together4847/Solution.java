class Solution {
    int minSwap(int[] arr, int k) {
        int n = arr.length;

        // Count elements that are <= k
        int good = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] <= k) {
                good++;
            }
        }

        // If there are no good elements or all are good
        if (good == 0 || good == n) {
            return 0;
        }

        // Count good elements in the first window
        int count = 0;

        for (int i = 0; i < good; i++) {
            if (arr[i] <= k) {
                count++;
            }
        }

        int maxCount = count;

        // Slide the window
        for (int i = good; i < n; i++) {

            // Remove the outgoing element
            if (arr[i - good] <= k) {
                count--;
            }

            // Add the incoming element
            if (arr[i] <= k) {
                count++;
            }

            maxCount = Math.max(maxCount, count);
        }

        // Minimum swaps required
        return good - maxCount;
    }
}
