
class Solution {
    public int maxlenSquare(int k, int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        long[][] prefix = new long[n + 1][m + 1];

        // Build 2D prefix sum
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                prefix[i][j] = mat[i - 1][j - 1]
                        + prefix[i - 1][j]
                        + prefix[i][j - 1]
                        - prefix[i - 1][j - 1];
            }
        }

        // Check square sizes from largest to smallest
        int maxSize = Math.min(n, m);

        for (int size = maxSize; size >= 1; size--) {

            for (int i = 0; i + size <= n; i++) {
                for (int j = 0; j + size <= m; j++) {

                    int r = i + size;
                    int c = j + size;

                    long sum = prefix[r][c]
                            - prefix[i][c]
                            - prefix[r][j]
                            + prefix[i][j];

                    if (sum <= k) {
                        return size;
                    }
                }
            }
        }

        return 0;
    }
}
