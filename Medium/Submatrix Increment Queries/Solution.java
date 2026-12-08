
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> solveQueries(int n, int[][] queries) {

        int[][] diff = new int[n + 1][n + 1];

        // Apply all rectangle updates
        for (int[] q : queries) {

            int a = q[0];
            int b = q[1];
            int c = q[2];
            int d = q[3];

            diff[a][b]++;

            diff[c + 1][b]--;
            diff[a][d + 1]--;

            diff[c + 1][d + 1]++;
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Calculate 2D prefix sum
        for (int i = 0; i < n; i++) {

            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {

                if (i > 0) {
                    diff[i][j] += diff[i - 1][j];
                }

                if (j > 0) {
                    diff[i][j] += diff[i][j - 1];
                }

                if (i > 0 && j > 0) {
                    diff[i][j] -= diff[i - 1][j - 1];
                }

                row.add(diff[i][j]);
            }

            result.add(row);
        }

        return result;
    }
}
