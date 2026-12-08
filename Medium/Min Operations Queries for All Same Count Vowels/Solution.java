
class Solution {
    public int[] minOperation(String s, int[][] queries) {

        int n = s.length();

        // Prefix counts for a, e, i, o, u and consonants
        int[][] prefix = new int[6][n + 1];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < 6; j++) {
                prefix[j][i + 1] = prefix[j][i];
            }

            char ch = s.charAt(i);

            if (ch == 'a') prefix[0][i + 1]++;
            else if (ch == 'e') prefix[1][i + 1]++;
            else if (ch == 'i') prefix[2][i + 1]++;
            else if (ch == 'o') prefix[3][i + 1]++;
            else if (ch == 'u') prefix[4][i + 1]++;
            else prefix[5][i + 1]++;
        }

        int[] result = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {

            int l = queries[q][0];
            int r = queries[q][1];

            int length = r - l + 1;

            int[] count = new int[5];
            int maxCount = 0;

            for (int j = 0; j < 5; j++) {

                count[j] = prefix[j][r + 1] - prefix[j][l];

                maxCount = Math.max(maxCount, count[j]);
            }

            int consonants =
                prefix[5][r + 1] - prefix[5][l];

            int target = Math.max(maxCount, (length + 4) / 5);

            result[q] = consonants + 5 * target - length;
        }

        return result;
    }
}
