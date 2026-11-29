class Solution {

    public int countSubarrays(int[] arr, int k) {

        return countAtMost(arr, k) - countAtMost(arr, k - 1);
    }

    private int countAtMost(int[] arr, int k) {

        int left = 0;
        int oddCount = 0;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            // Check whether current element is odd
            if (arr[right] % 2 != 0) {
                oddCount++;
            }

            // Shrink window if odd count exceeds k
            while (oddCount > k) {

                if (arr[left] % 2 != 0) {
                    oddCount--;
                }

                left++;
            }

            // Count valid subarrays ending at right
            count += right - left + 1;
        }

        return (int) count;
    }
}
