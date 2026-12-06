
class Solution {
    void radixSort(int[] arr) {

        int n = arr.length;

        // Find the maximum element
        int max = arr[0];

        for (int num : arr) {
            max = Math.max(max, num);
        }

        // Process each digit position
        for (int exp = 1; max / exp > 0; exp *= 10) {

            int[] output = new int[n];
            int[] count = new int[10];

            // Count frequency of each digit
            for (int num : arr) {
                int digit = (num / exp) % 10;
                count[digit]++;
            }

            // Calculate cumulative frequency
            for (int i = 1; i < 10; i++) {
                count[i] += count[i - 1];
            }

            // Build output array (stable sorting)
            for (int i = n - 1; i >= 0; i--) {
                int digit = (arr[i] / exp) % 10;
                output[--count[digit]] = arr[i];
            }

            // Copy sorted values back
            for (int i = 0; i < n; i++) {
                arr[i] = output[i];
            }
        }
    }
}
