
class Solution {

    int[][] directions = {
        {-1, 0},  // North
        {1, 0},   // South
        {0, -1},  // West
        {0, 1}    // East
    };

    void bfs(int[][] mat, boolean[][] visited,
             Queue<int[]> queue) {

        int n = mat.length;
        int m = mat[0].length;

        while (!queue.isEmpty()) {

            int[] cell = queue.poll();

            int r = cell[0];
            int c = cell[1];

            for (int[] dir : directions) {

                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr < 0 || nc < 0 ||
                    nr >= n || nc >= m ||
                    visited[nr][nc]) {
                    continue;
                }

                // Reverse traversal condition
                if (mat[nr][nc] >= mat[r][c]) {

                    visited[nr][nc] = true;
                    queue.add(new int[]{nr, nc});
                }
            }
        }
    }

    public int countCoordinates(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        boolean[][] reachP = new boolean[n][m];
        boolean[][] reachQ = new boolean[n][m];

        Queue<int[]> queueP = new LinkedList<>();
        Queue<int[]> queueQ = new LinkedList<>();

        // Station P: Top and Left boundaries
        for (int i = 0; i < n; i++) {
            if (!reachP[i][0]) {
                reachP[i][0] = true;
                queueP.add(new int[]{i, 0});
            }
        }

        for (int j = 0; j < m; j++) {
            if (!reachP[0][j]) {
                reachP[0][j] = true;
                queueP.add(new int[]{0, j});
            }
        }

        // Station Q: Bottom and Right boundaries
        for (int i = 0; i < n; i++) {
            if (!reachQ[i][m - 1]) {
                reachQ[i][m - 1] = true;
                queueQ.add(new int[]{i, m - 1});
            }
        }

        for (int j = 0; j < m; j++) {
            if (!reachQ[n - 1][j]) {
                reachQ[n - 1][j] = true;
                queueQ.add(new int[]{n - 1, j});
            }
        }

        // BFS from both stations
        bfs(mat, reachP, queueP);
        bfs(mat, reachQ, queueQ);

        // Count cells reachable from both stations
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (reachP[i][j] && reachQ[i][j]) {
                    count++;
                }
            }
        }

        return count;
    }
}
