class Solution {
    public int minRemovals(int[] arr, int k) {

        int n = arr.length;
        long totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        long target = totalSum - k;

        // If target is negative, it is impossible
        if (target < 0) {
            return -1;
        }

        // If target is zero, remove the entire array
        if (target == 0) {
            return n;
        }

        int left = 0;
        long windowSum = 0;
        int maxLength = -1;

        for (int right = 0; right < n; right++) {

            windowSum += arr[right];

            while (windowSum > target && left <= right) {
                windowSum -= arr[left];
                left++;
            }

            if (windowSum == target) {
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }

        return maxLength == -1 ? -1 : n - maxLength;
    }
}
