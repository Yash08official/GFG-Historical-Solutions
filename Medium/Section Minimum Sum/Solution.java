
import java.util.*;

class Solution {
    ArrayList<Integer> sectionMinSum(int mat[][], int queries[][]) {

        int n = mat.length;
        int m = mat[0].length;

        int[][] tl = new int[n][m];
        int[][] tr = new int[n][m];
        int[][] bl = new int[n][m];
        int[][] br = new int[n][m];

        // 1. Top-left minimum
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                tl[i][j] = mat[i][j];

                if (i > 0)
                    tl[i][j] = Math.min(tl[i][j], tl[i - 1][j]);

                if (j > 0)
                    tl[i][j] = Math.min(tl[i][j], tl[i][j - 1]);
            }
        }

        // 2. Top-right minimum
        for (int i = 0; i < n; i++) {
            for (int j = m - 1; j >= 0; j--) {

                tr[i][j] = mat[i][j];

                if (i > 0)
                    tr[i][j] = Math.min(tr[i][j], tr[i - 1][j]);

                if (j < m - 1)
                    tr[i][j] = Math.min(tr[i][j], tr[i][j + 1]);
            }
        }

        // 3. Bottom-left minimum
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < m; j++) {

                bl[i][j] = mat[i][j];

                if (i < n - 1)
                    bl[i][j] = Math.min(bl[i][j], bl[i + 1][j]);

                if (j > 0)
                    bl[i][j] = Math.min(bl[i][j], bl[i][j - 1]);
            }
        }

        // 4. Bottom-right minimum
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {

                br[i][j] = mat[i][j];

                if (i < n - 1)
                    br[i][j] = Math.min(br[i][j], br[i + 1][j]);

                if (j < m - 1)
                    br[i][j] = Math.min(br[i][j], br[i][j + 1]);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Answer each query
        for (int[] query : queries) {

            int r = query[0] - 1;
            int c = query[1] - 1;

            int sum = 0;

            // Top-left section
            if (r > 0 && c > 0)
                sum += tl[r - 1][c - 1];

            // Top-right section
            if (r > 0 && c < m - 1)
                sum += tr[r - 1][c + 1];

            // Bottom-left section
            if (r < n - 1 && c > 0)
                sum += bl[r + 1][c - 1];

            // Bottom-right section
            if (r < n - 1 && c < m - 1)
                sum += br[r + 1][c + 1];

            result.add(sum);
        }

        return result;
    }
}
