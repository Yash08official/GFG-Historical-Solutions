
import java.util.*;

class Solution {
    public ArrayList<Integer> specialSum(int[] arr, int[][] queries) {

        int n = arr.length;

        long[] prefix = new long[n + 1];

        // Build prefix sum
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        long totalSum = prefix[n];

        ArrayList<Integer> result = new ArrayList<>();

        // Process queries
        for (int[] query : queries) {

            int l = query[0];
            int r = query[1];

            long subarraySum = prefix[r + 1] - prefix[l];

            long answer = totalSum - subarraySum;

            result.add((int) answer);
        }

        return result;
    }
}
