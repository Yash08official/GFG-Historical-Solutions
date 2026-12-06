
import java.util.*;

class Solution {
    public void diagonalSort(int[][] mat) {

        int rows = mat.length;
        int cols = mat[0].length;

        // Sort lower-left diagonals in ascending order
        for (int i = 1; i < rows; i++) {
            sortDiagonal(mat, i, 0, true);
        }

        // Sort upper-right diagonals in descending order
        for (int j = 1; j < cols; j++) {
            sortDiagonal(mat, 0, j, false);
        }
    }

    private void sortDiagonal(int[][] mat, int row,
                              int col, boolean ascending) {

        int rows = mat.length;
        int cols = mat[0].length;

        ArrayList<Integer> list = new ArrayList<>();

        // Collect diagonal elements
        int i = row;
        int j = col;

        while (i < rows && j < cols) {
            list.add(mat[i][j]);
            i++;
            j++;
        }

        // Sort elements in ascending order
        Collections.sort(list);

        // Put sorted elements back into the matrix
        i = row;
        j = col;

        for (int k = 0; k < list.size(); k++) {

            if (ascending) {
                mat[i][j] = list.get(k);
            } else {
                mat[i][j] = list.get(list.size() - 1 - k);
            }

            i++;
            j++;
        }
    }
}
