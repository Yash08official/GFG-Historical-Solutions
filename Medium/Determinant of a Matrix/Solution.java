
class Solution {
    public int determinantMat(int[][] mat) {
        int n = mat.length;
        long[][] a = new long[n][n];

        // Copy original matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = mat[i][j];
            }
        }

        long det = 1;
        int sign = 1;

        for (int i = 0; i < n; i++) {

            // Find pivot row
            int pivot = i;

            for (int j = i + 1; j < n; j++) {
                if (Math.abs(a[j][i]) > Math.abs(a[pivot][i])) {
                    pivot = j;
                }
            }

            // If pivot is zero, determinant is zero
            if (a[pivot][i] == 0) {
                return 0;
            }

            // Swap rows if required
            if (pivot != i) {
                long[] temp = a[i];
                a[i] = a[pivot];
                a[pivot] = temp;
                sign *= -1;
            }

            long pivotValue = a[i][i];

            // Eliminate elements below pivot
            for (int j = i + 1; j < n; j++) {
                for (int k = i + 1; k < n; k++) {
                    a[j][k] = a[j][k] * pivotValue
                            - a[j][i] * a[i][k];
                }

                // Divide by previous pivot (Bareiss algorithm)
                if (i > 0) {
                    for (int k = i + 1; k < n; k++) {
                        a[j][k] /= a[i - 1][i - 1];
                    }
                }

                a[j][i] = 0;
            }
        }

        det = a[n - 1][n - 1] * sign;

        return (int) det;
    }
}
