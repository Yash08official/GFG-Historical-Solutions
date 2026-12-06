
import java.util.*;

class Solution {
    public ArrayList<Integer> optimalArray(int[] arr) {
        int n = arr.length;

        ArrayList<Integer> result = new ArrayList<>();

        long leftSum = 0;
        long rightSum = 0;

        for (int i = 0; i < n; i++) {

            if (i > 0) {
                int prevMedian = (i - 1) / 2;
                int median = i / 2;

                if (median == prevMedian) {
                    // New element is added to the right side
                    rightSum += arr[i];
                } else {
                    // Previous median moves to the left side
                    leftSum += arr[prevMedian];

                    // New median was previously in the right side
                    rightSum -= arr[median];

                    // Add the new element to the right side
                    rightSum += arr[i];
                }
            }

            long mid = arr[i / 2];

            long leftCost = mid * (i / 2) - leftSum;

            long rightCost = rightSum - mid * (i - i / 2);

            long totalCost = leftCost + rightCost;

            result.add((int) totalCost);
        }

        return result;
    }
}
