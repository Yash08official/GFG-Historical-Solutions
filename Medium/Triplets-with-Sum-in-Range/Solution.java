
import java.util.*;

class Solution {
    public int countTriplets(int[] arr, int l, int r) {
        Arrays.sort(arr);

        long answer = countAtMost(arr, r) - countAtMost(arr, l - 1);

        return (int) answer;
    }

    private long countAtMost(int[] arr, long target) {
        int n = arr.length;
        long count = 0;

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long sum = (long) arr[i] + arr[left] + arr[right];

                if (sum <= target) {
                    // All elements from left+1 to right
                    // will also form valid triplets with i and left.
                    count += right - left;
                    left++;
                } else {
                    right--;
                }
            }
        }

        return count;
    }
}
