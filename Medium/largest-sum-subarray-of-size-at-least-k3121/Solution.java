class Solution {
    public int maxSumWithK(int[] arr, int k) {
        int n = arr.length;

        int windowSum = 0;

        // Sum of the first k elements
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        int maxEnding = 0;

        for (int i = k; i < n; i++) {

            // Maximum subarray sum ending before the current window
            maxEnding = Math.max(arr[i - k], maxEnding + arr[i - k]);

            // Slide the window by one position
            windowSum += arr[i] - arr[i - k];

            // Extend the current window if the previous subarray has positive sum
            int currentSum = windowSum + Math.max(0, maxEnding);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}
