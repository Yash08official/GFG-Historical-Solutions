
class Solution {
    public int altProduct(int[] arr) {

        int[] freq = new int[101];

        // Step 1: Count frequencies
        for (int num : arr) {
            freq[num]++;
        }

        // Step 2: Reconstruct the sorted array
        int n = arr.length;
        int[] sorted = new int[n];

        int index = 0;

        for (int i = 0; i <= 100; i++) {
            while (freq[i] > 0) {
                sorted[index++] = i;
                freq[i]--;
            }
        }

        // Step 3: Pair smallest with largest
        int left = 0;
        int right = n - 1;

        int sum = 0;

        while (left < right) {
            sum += sorted[left] * sorted[right];

            left++;
            right--;
        }

        return sum;
    }
}
