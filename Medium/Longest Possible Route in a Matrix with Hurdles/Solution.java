class Solution {

    int[] dx = {-1, 1, 0, 0};
    int[] dy = {0, 0, -1, 1};

    int maxLength;

    public int longestPath(int[][] mat, int xs, int ys, int xd, int yd) {

        int n = mat.length;
        int m = mat[0].length;

        if (mat[xs][ys] == 0 || mat[xd][yd] == 0) {
            return -1;
        }

        boolean[][] visited = new boolean[n][m];

        maxLength = -1;

        dfs(mat, xs, ys, xd, yd, 0, visited);

        return maxLength;
    }

    private void dfs(
        int[][] mat,
        int x,
        int y,
        int xd,
        int yd,
        int length,
        boolean[][] visited
    ) {

        // Destination reached
        if (x == xd && y == yd) {
            maxLength = Math.max(maxLength, length);
            return;
        }

        visited[x][y] = true;

        int n = mat.length;
        int m = mat[0].length;

        // Explore four directions
        for (int i = 0; i < 4; i++) {

            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx >= 0 && ny >= 0 &&
                nx < n && ny < m &&
                mat[nx][ny] == 1 &&
                !visited[nx][ny]) {

                dfs(
                    mat, nx, ny,
                    xd, yd,
                    length + 1,
                    visited
                );
            }
        }

        // Backtracking
        visited[x][y] = false;
    }
}
