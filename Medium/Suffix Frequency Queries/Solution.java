
import java.util.*;

class Solution {
    public ArrayList<Integer> solveQueries(int[] arr, int[][] queries) {

        int n = arr.length;

        int[] freq = new int[100001];
        int[] suffixFreq = new int[n];

        // Step 1: Calculate suffix frequencies
        for (int i = n - 1; i >= 0; i--) {

            freq[arr[i]]++;

            suffixFreq[i] = freq[arr[i]];
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Step 2: Process each query
        for (int[] query : queries) {

            int l = query[0];
            int r = query[1];
            int k = query[2];

            int count = 0;

            for (int i = l; i <= r; i++) {

                if (suffixFreq[i] == k) {
                    count++;
                }
            }

            result.add(count);
        }

        return result;
    }
}
