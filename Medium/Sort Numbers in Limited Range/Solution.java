
class Solution {
    public void sortArray(int[] arr) {
        int n = arr.length;

        int[] output = new int[n];
        int[] count = new int[n];

        // Sort using units digit (base n)
        countingSort(arr, output, count, n, 1);

        // Sort using next digit (base n)
        countingSort(arr, output, count, n, n);
    }

    private void countingSort(int[] arr, int[] output,
                              int[] count, int n, int divisor) {

        // Reset frequency array
        for (int i = 0; i < n; i++) {
            count[i] = 0;
        }

        // Count digit frequencies
        for (int num : arr) {
            int digit = (num / divisor) % n;
            count[digit]++;
        }

        // Calculate cumulative frequencies
        for (int i = 1; i < n; i++) {
            count[i] += count[i - 1];
        }

        // Build output array from right to left (stable sorting)
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / divisor) % n;
            output[--count[digit]] = arr[i];
        }

        // Copy sorted values back
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
}
