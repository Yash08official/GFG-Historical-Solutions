
class Solution {
    public int cntWays(int[] arr) {
        int n = arr.length;

        int leftEven = 0, leftOdd = 0;
        int rightEven = 0, rightOdd = 0;

        // Calculate initial right-side sums
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                rightEven += arr[i];
            } else {
                rightOdd += arr[i];
            }
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            // Remove current element from right-side sums
            if (i % 2 == 0) {
                rightEven -= arr[i];
            } else {
                rightOdd -= arr[i];
            }

            // Calculate sums after deletion
            int evenSum = leftEven + rightOdd;
            int oddSum = leftOdd + rightEven;

            if (evenSum == oddSum) {
                count++;
            }

            // Move current element to left side
            if (i % 2 == 0) {
                leftEven += arr[i];
            } else {
                leftOdd += arr[i];
            }
        }

        return count;
    }
}
