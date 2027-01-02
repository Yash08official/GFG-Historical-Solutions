
class Solution {

    public int countSubarrays(int[] arr, int l, int r) {

        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int limit) {

        int left = 0;
        long count = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] > limit) {
                left = right + 1;
            }

            count += right - left + 1;
        }

        return (int) count;
    }
}
