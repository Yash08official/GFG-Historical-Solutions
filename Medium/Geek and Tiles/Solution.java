
class Solution {
    static final long MOD = 1000000007L;

    public int countTilings(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;

        long[][] base = {
            {2, 0, 1},
            {1, 0, 0},
            {0, 1, 0}
        };

        long[][] result = power(base, n - 2);

        // Initial vector: [dp[2], dp[1], dp[0]]
        long answer = (
            result[0][0] * 2 +
            result[0][1] +
            result[0][2]
        ) % MOD;

        return (int) answer;
    }

    long[][] power(long[][] matrix, int exp) {
        long[][] ans = {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };

        while (exp > 0) {
            if ((exp & 1) == 1) {
                ans = multiply(ans, matrix);
            }

            matrix = multiply(matrix, matrix);
            exp >>= 1;
        }

        return ans;
    }

    long[][] multiply(long[][] a, long[][] b) {
        long[][] res = new long[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    res[i][j] = (
                        res[i][j] + a[i][k] * b[k][j]
                    ) % MOD;
                }
            }
        }

        return res;
    }
}
