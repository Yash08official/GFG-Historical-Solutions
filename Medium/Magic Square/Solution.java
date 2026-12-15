
class Solution {
    public boolean magicSquare(int[][] mat) {
        int n = mat.length;

        boolean[] seen = new boolean[n * n + 1];

        int targetSum = n * (n * n + 1) / 2;

        int diagonal1 = 0;
        int diagonal2 = 0;

        for (int i = 0; i < n; i++) {
            int rowSum = 0;
            int colSum = 0;

            for (int j = 0; j < n; j++) {
                int value = mat[i][j];

                // Check valid range and duplicates
                if (value < 1 || value > n * n || seen[value]) {
                    return false;
                }

                seen[value] = true;

                rowSum += value;
                colSum += mat[j][i];

                if (i == j) {
                    diagonal1 += value;
                }

                if (i + j == n - 1) {
                    diagonal2 += value;
                }
            }

            if (rowSum != targetSum || colSum != targetSum) {
                return false;
            }
        }

        return diagonal1 == targetSum && diagonal2 == targetSum;
    }
}
