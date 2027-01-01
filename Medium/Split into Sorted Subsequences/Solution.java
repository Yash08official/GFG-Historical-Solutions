
import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();

        int[] tails = new int[n];
        int len = 0;

        for (int x : arr) {
            int left = 0;
            int right = len;

            // Find first element strictly greater than x
            while (left < right) {
                int mid = left + (right - left) / 2;

                if (tails[mid] <= x) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = x;

            if (left == len) {
                len++;
            }
        }

        return len;
    }
}
