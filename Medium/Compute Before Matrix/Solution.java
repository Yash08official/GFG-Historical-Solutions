
class Solution {
    public int[][] computeBeforeMatrix(int[][] after) {

        int n = after.length;
        int m = after[0].length;

        int[][] before = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                before[i][j] = after[i][j];

                if (i > 0) {
                    before[i][j] -= after[i - 1][j];
                }

                if (j > 0) {
                    before[i][j] -= after[i][j - 1];
                }

                if (i > 0 && j > 0) {
                    before[i][j] += after[i - 1][j - 1];
                }
            }
        }

        return before;
    }
}
