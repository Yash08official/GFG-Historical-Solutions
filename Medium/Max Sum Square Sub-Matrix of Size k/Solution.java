
class Solution {
    public int maximumSum(int[][] mat, int k) {
        int n = mat.length;

        long[][] prefix = new long[n + 1][n + 1];

        // Build 2D prefix sum
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                prefix[i][j] = mat[i - 1][j - 1]
                             + prefix[i - 1][j]
                             + prefix[i][j - 1]
                             - prefix[i - 1][j - 1];
            }
        }

        long maxSum = Long.MIN_VALUE;

        // Check every k x k submatrix
        for (int i = 0; i <= n - k; i++) {
            for (int j = 0; j <= n - k; j++) {

                int r2 = i + k;
                int c2 = j + k;

                long sum = prefix[r2][c2]
                         - prefix[i][c2]
                         - prefix[r2][j]
                         + prefix[i][j];

                maxSum = Math.max(maxSum, sum);
            }
        }

        return (int) maxSum;
    }
}
