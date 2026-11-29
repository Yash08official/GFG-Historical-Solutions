class Solution {
    public int minSwaps(int[] arr) {

        int n = arr.length;
        int totalOnes = 0;

        // Count total number of 1s
        for (int num : arr) {
            if (num == 1) {
                totalOnes++;
            }
        }

        // No swaps needed if there are 0 or 1 ones
        if (totalOnes <= 1) {
            return 0;
        }

        // Count 1s in the first window
        int count = 0;

        for (int i = 0; i < totalOnes; i++) {
            if (arr[i] == 1) {
                count++;
            }
        }

        int maxOnes = count;

        // Slide the window circularly
        for (int i = 0; i < n; i++) {

            // Remove the element leaving the window
            if (arr[i] == 1) {
                count--;
            }

            // Add the new element entering the window
            if (arr[(i + totalOnes) % n] == 1) {
                count++;
            }

            maxOnes = Math.max(maxOnes, count);
        }

        return totalOnes - maxOnes;
    }
}
