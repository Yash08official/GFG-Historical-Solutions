
class Solution {
    public int findElement(int[][] mat) {
        int n = mat.length;

        int zeroRow = -1, zeroCol = -1;

        // Find the position of zero
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    zeroRow = i;
                    zeroCol = j;
                }
            }
        }

        long target = -1;

        // Find target sum from a row not containing zero
        for (int i = 0; i < n; i++) {
            if (i == zeroRow) continue;

            long sum = 0;
            for (int j = 0; j < n; j++) {
                sum += mat[i][j];
            }

            if (target == -1) {
                target = sum;
            } else if (target != sum) {
                return -1;
            }
        }

        // Handle the case where no unaffected row exists
        // (for a 1x1 matrix, no valid positive replacement exists)
        if (target == -1) {
            return -1;
        }

        // Check all rows
        for (int i = 0; i < n; i++) {
            long sum = 0;

            for (int j = 0; j < n; j++) {
                sum += mat[i][j];
            }

            if (i == zeroRow) {
                if (sum >= target) return -1;
                if (target - sum <= 0) return -1;
            } else if (sum != target) {
                return -1;
            }
        }

        long required = target;

        // Check zero's row
        long rowSum = 0;
        for (int j = 0; j < n; j++) {
            rowSum += mat[zeroRow][j];
        }
        required = target - rowSum;

        if (required <= 0 || required > Integer.MAX_VALUE) {
            return -1;
        }

        // Check zero's column
        long colSum = 0;
        for (int i = 0; i < n; i++) {
            colSum += mat[i][zeroCol];
        }

        if (target - colSum != required) {
            return -1;
        }

        // Check main diagonal if it contains zero
        if (zeroRow == zeroCol) {
            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum += mat[i][i];
            }

            if (target - sum != required) {
                return -1;
            }
        }

        // Check secondary diagonal if it contains zero
        if (zeroRow + zeroCol == n - 1) {
            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum += mat[i][n - 1 - i];
            }

            if (target - sum != required) {
                return -1;
            }
        }

        return (int) required;
    }
}
