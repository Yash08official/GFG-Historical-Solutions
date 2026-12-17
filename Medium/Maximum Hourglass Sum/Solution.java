
class Solution {
    public int maxHourglass(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        // Minimum size required is 3 x 3
        if (n < 3 || m < 3) {
            return -1;
        }

        int maxSum = Integer.MIN_VALUE;

        // Check every possible 3 x 3 window
        for (int i = 0; i <= n - 3; i++) {
            for (int j = 0; j <= m - 3; j++) {

                int sum = 0;

                // Top row
                sum += mat[i][j];
                sum += mat[i][j + 1];
                sum += mat[i][j + 2];

                // Middle element
                sum += mat[i + 1][j + 1];

                // Bottom row
                sum += mat[i + 2][j];
                sum += mat[i + 2][j + 1];
                sum += mat[i + 2][j + 2];

                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
