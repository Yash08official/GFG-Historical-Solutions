
import java.util.*;

class Solution {
    public ArrayList<Integer> rangeSumQueries(int[] arr, int[][] queries) {
        
        int n = arr.length;
        long[] prefix = new long[n + 1];

        // Build prefix sum array
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Answer each query
        for (int[] query : queries) {
            int l = query[0];
            int r = query[1];

            long sum = prefix[r + 1] - prefix[l];

            result.add((int) sum);
        }

        return result;
    }
}
