
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> applyDiff2D(int[][] mat, int[][] opr) {

        int n = mat.length;
        int m = mat[0].length;

        // Extra row and column for boundary updates
        int[][] diff = new int[n + 1][m + 1];

        // Apply all rectangle operations
        for (int[] operation : opr) {

            int v = operation[0];
            int r1 = operation[1];
            int c1 = operation[2];
            int r2 = operation[3];
            int c2 = operation[4];

            diff[r1][c1] += v;
            diff[r2 + 1][c1] -= v;
            diff[r1][c2 + 1] -= v;
            diff[r2 + 1][c2 + 1] += v;
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Calculate 2D prefix sum and update original matrix
        for (int i = 0; i < n; i++) {

            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < m; j++) {

                if (i > 0) {
                    diff[i][j] += diff[i - 1][j];
                }

                if (j > 0) {
                    diff[i][j] += diff[i][j - 1];
                }

                if (i > 0 && j > 0) {
                    diff[i][j] -= diff[i - 1][j - 1];
                }

                int value = mat[i][j] + diff[i][j];

                row.add(value);
            }

            result.add(row);
        }

        return result;
    }
}
