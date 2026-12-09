
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> allPaths(int[][] mat) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        ArrayList<Integer> path = new ArrayList<>();

        int n = mat.length;
        int m = mat[0].length;

        findPaths(0, 0, mat, path, result, n, m);

        return result;
    }

    void findPaths(
        int i,
        int j,
        int[][] mat,
        ArrayList<Integer> path,
        ArrayList<ArrayList<Integer>> result,
        int n,
        int m
    ) {

        // Add current cell value
        path.add(mat[i][j]);

        // Destination reached
        if (i == n - 1 && j == m - 1) {

            result.add(new ArrayList<>(path));

            path.remove(path.size() - 1);
            return;
        }

        // Move Right
        if (j + 1 < m) {
            findPaths(i, j + 1, mat, path, result, n, m);
        }

        // Move Down
        if (i + 1 < n) {
            findPaths(i + 1, j, mat, path, result, n, m);
        }

        // Backtrack
        path.remove(path.size() - 1);
    }
}
