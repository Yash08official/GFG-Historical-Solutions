class Solution {
    public int countSubarray(int[] arr, int k) {
        if (k <= 1) {
            return 0;
        }

        int left = 0;
        long product = 1;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            // Include current element
            product *= arr[right];

            // Shrink window while product is >= k
            while (product >= k) {
                product /= arr[left];
                left++;
            }

            // Count all valid subarrays ending at right
            count += right - left + 1;
        }

        return (int) count;
    }
}
