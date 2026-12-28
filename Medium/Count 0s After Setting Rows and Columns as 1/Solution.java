
import java.util.*;

class Solution {
    public ArrayList<Integer> countZero(int n, int[][] arr) {
        boolean[] row = new boolean[n];
        boolean[] col = new boolean[n];

        int filledRows = 0;
        int filledCols = 0;

        ArrayList<Integer> result = new ArrayList<>();

        for (int[] operation : arr) {
            int r = operation[0] - 1;
            int c = operation[1] - 1;

            // Mark row as filled
            if (!row[r]) {
                row[r] = true;
                filledRows++;
            }

            // Mark column as filled
            if (!col[c]) {
                col[c] = true;
                filledCols++;
            }

            // Calculate remaining zero cells
            int zeros = (n - filledRows) * (n - filledCols);

            result.add(zeros);
        }

        return result;
    }
}
