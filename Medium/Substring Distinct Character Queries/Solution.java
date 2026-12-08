
import java.util.*;

class Solution {
    public ArrayList<Integer> solveQueries(String s, int[][] queries) {
        
        int n = s.length();
        int[][] prefix = new int[n + 1][26];

        // Build prefix frequency array
        for (int i = 1; i <= n; i++) {
            // Copy previous character frequencies
            for (int j = 0; j < 26; j++) {
                prefix[i][j] = prefix[i - 1][j];
            }

            // Update frequency of current character
            int ch = s.charAt(i - 1) - 'a';
            prefix[i][ch]++;
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Process each query
        for (int[] query : queries) {
            int l = query[0];
            int r = query[1];

            int distinct = 0;

            for (int j = 0; j < 26; j++) {
                int frequency = prefix[r][j] - prefix[l - 1][j];

                if (frequency > 0) {
                    distinct++;
                }
            }

            result.add(distinct);
        }

        return result;
    }
}
