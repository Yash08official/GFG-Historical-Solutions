
class Solution {
    static final int MOD = 1000000007;

    public int countPalindromicPaths(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int totalSteps = n + m - 2;
        int half = totalSteps / 2;

        // Starting and ending characters must match
        if (matrix[0][0] != matrix[n - 1][m - 1]) {
            return 0;
        }

        int[][] dp = new int[n][n];
        dp[0][n - 1] = 1;

        // Move both pointers towards the centre
        for (int k = 0; k < half; k++) {
            int[][] next = new int[n][n];

            for (int r1 = 0; r1 < n; r1++) {
                int c1 = k - r1;

                if (c1 < 0 || c1 >= m) {
                    continue;
                }

                for (int r2 = 0; r2 < n; r2++) {
                    if (dp[r1][r2] == 0) {
                        continue;
                    }

                    int c2 = totalSteps - k - r2;

                    if (c2 < 0 || c2 >= m) {
                        continue;
                    }

                    // First pointer: right or down
                    for (int dr1 = 0; dr1 <= 1; dr1++) {
                        int nr1 = r1 + dr1;
                        int nc1 = c1 + (1 - dr1);

                        if (nr1 >= n || nc1 >= m) {
                            continue;
                        }

                        // Second pointer: left or up
                        for (int dr2 = -1; dr2 <= 0; dr2++) {
                            int nr2 = r2 + dr2;
                            int nc2 = c2 - (1 + dr2);

                            if (nr2 < 0 || nc2 < 0) {
                                continue;
                            }

                            if (matrix[nr1][nc1] == matrix[nr2][nc2]) {
                                next[nr1][nr2] =
                                    (int) ((next[nr1][nr2]
                                    + (long) dp[r1][r2]) % MOD);
                            }
                        }
                    }
                }
            }

            dp = next;
        }

        int answer = 0;

        if (totalSteps % 2 == 0) {
            // Even distance: both pointers meet at the same cell
            for (int r = 0; r < n; r++) {
                answer = (answer + dp[r][r]) % MOD;
            }
        } else {
            // Odd distance: pointers must be adjacent
            for (int r = 0; r < n; r++) {
                // Same row, adjacent columns
                answer = (answer + dp[r][r]) % MOD;

                // Same column, adjacent rows
                if (r + 1 < n) {
                    answer = (answer + dp[r][r + 1]) % MOD;
                }
            }
        }

        return answer;
    }
}
