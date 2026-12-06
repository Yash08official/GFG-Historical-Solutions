
import java.util.*;

class Solution {
    public int maxMinDiff(int[] arr, int k) {

        // Step 1: Sort the array
        Arrays.sort(arr);

        int n = arr.length;

        int low = 0;
        int high = arr[n - 1] - arr[0];

        int answer = 0;

        // Step 2: Binary search on minimum difference
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (isPossible(arr, k, mid)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }

    private boolean isPossible(int[] arr, int k, int diff) {

        int count = 1;
        int lastSelected = arr[0];

        // Greedily select elements
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] - lastSelected >= diff) {
                count++;
                lastSelected = arr[i];
            }

            if (count >= k) {
                return true;
            }
        }

        return false;
    }
}
