
class Solution {

    public ArrayList<ArrayList<Integer>> shortestDist(int[][] mat) {
        int n = mat.length;

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        // Initialize the result matrix with 0
        int[][] path = new int[n][n];

        // Memoization: cells from which destination is unreachable
        boolean[][] dead = new boolean[n][n];

        // Start DFS only if starting cell is not blocked
        if (mat[0][0] == 0 || !dfs(mat, path, dead, 0, 0, n)) {
            ArrayList<Integer> row = new ArrayList<>();
            row.add(-1);
            ans.add(row);
            return ans;
        }

        // Convert the path matrix into ArrayList of ArrayLists
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add(path[i][j]);
            }

            ans.add(row);
        }

        return ans;
    }

    private boolean dfs(int[][] mat, int[][] path,
                        boolean[][] dead, int r, int c, int n) {

        // Destination reached
        if (r == n - 1 && c == n - 1) {
            path[r][c] = 1;
            return true;
        }

        // Already explored and found no valid path
        if (dead[r][c]) {
            return false;
        }

        // Mark current cell as part of the path
        path[r][c] = 1;

        int maxJump = mat[r][c];

        // Try smaller jumps first
        for (int jump = 1; jump <= maxJump; jump++) {

            // 1. Try moving RIGHT first
            int nextC = c + jump;

            if (nextC < n && mat[r][nextC] != 0) {
                if (dfs(mat, path, dead, r, nextC, n)) {
                    return true;
                }
            }

            // 2. Try moving DOWN next
            int nextR = r + jump;

            if (nextR < n && mat[nextR][c] != 0) {
                if (dfs(mat, path, dead, nextR, c, n)) {
                    return true;
                }
            }
        }

        // No valid path from this cell
        path[r][c] = 0;
        dead[r][c] = true;

        return false;
    }
}
