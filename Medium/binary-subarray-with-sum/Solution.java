class Solution {

    public int numberOfSubarrays(int[] arr, int target) {

        return countAtMost(arr, target)
             - countAtMost(arr, target - 1);
    }

    private int countAtMost(int[] arr, int limit) {

        if (limit < 0) {
            return 0;
        }

        int left = 0;
        int windowSum = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            windowSum += arr[right];

            while (windowSum > limit) {
                windowSum -= arr[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
