
class Solution {
    public int minOperation(int[][] mat) {
        int n = mat.length;

        long[] colSum = new long[n];

        // Calculate sum of every column
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) {
                colSum[j] += mat[i][j];
            }
        }

        long minOperations = Long.MAX_VALUE;

        // Try every row as the common beautiful row
        for (int i = 0; i < n; i++) {
            long operations = 0;

            for (int j = 0; j < n; j++) {
                operations += Math.abs(
                    colSum[j] - 2L * mat[i][j]
                );
            }

            minOperations = Math.min(minOperations, operations);
        }

        return (int) minOperations;
    }
}
