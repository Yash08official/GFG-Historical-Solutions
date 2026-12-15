
class Solution {
    public void findNextGen(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        // First pass: Calculate and store next state
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int liveNeighbours = 0;

                for (int d = 0; d < 8; d++) {
                    int ni = i + dx[d];
                    int nj = j + dy[d];

                    if (ni >= 0 && ni < m && nj >= 0 && nj < n) {
                        liveNeighbours += mat[ni][nj] & 1;
                    }
                }

                int current = mat[i][j] & 1;
                int next = 0;

                if (current == 1) {
                    if (liveNeighbours == 2 || liveNeighbours == 3) {
                        next = 1;
                    }
                } else {
                    if (liveNeighbours == 3) {
                        next = 1;
                    }
                }

                // Store next state in the second bit
                mat[i][j] |= (next << 1);
            }
        }

        // Second pass: Extract next generation
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = (mat[i][j] >> 1) & 1;
            }
        }
    }
}
