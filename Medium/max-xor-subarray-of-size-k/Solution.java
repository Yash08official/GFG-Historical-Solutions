class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {

        int n = arr.length;

        int currentXor = 0;

        // Calculate XOR of first window
        for (int i = 0; i < k; i++) {
            currentXor ^= arr[i];
        }

        int maxXor = currentXor;

        // Slide the window
        for (int i = k; i < n; i++) {

            // Remove the outgoing element
            currentXor ^= arr[i - k];

            // Add the incoming element
            currentXor ^= arr[i];

            maxXor = Math.max(maxXor, currentXor);
        }

        return maxXor;
    }
}
