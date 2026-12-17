
class Solution {

    static ArrayList<Integer> matrixSum(int mat[][], int queries[][]) {

        int n = mat.length;
        int m = mat[0].length;

        ArrayList<Integer> ans = new ArrayList<>();

        // Build 2D prefix sum
        long[][] prefix = new long[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                prefix[i][j] = mat[i - 1][j - 1]
                             + prefix[i - 1][j]
                             + prefix[i][j - 1]
                             - prefix[i - 1][j - 1];
            }
        }

        // Process queries
        for (int[] query : queries) {

            int k = query[0];
            int r = query[1];
            int c = query[2];

            // Outer square boundaries
            int r1 = Math.max(0, r - k);
            int c1 = Math.max(0, c - k);
            int r2 = Math.min(n - 1, r + k);
            int c2 = Math.min(m - 1, c + k);

            // Sum of outer square
            long outerSum = getSum(prefix, r1, c1, r2, c2);

            // Inner square boundaries
            int ir1 = Math.max(0, r - (k - 1));
            int ic1 = Math.max(0, c - (k - 1));
            int ir2 = Math.min(n - 1, r + (k - 1));
            int ic2 = Math.min(m - 1, c + (k - 1));

            // Sum of inner square
            long innerSum = getSum(prefix, ir1, ic1, ir2, ic2);

            // Exactly k hops
            ans.add((int)(outerSum - innerSum));
        }

        return ans;
    }

    // Calculate sum of a rectangular region
    static long getSum(long[][] prefix,
                       int r1, int c1, int r2, int c2) {

        return prefix[r2 + 1][c2 + 1]
             - prefix[r1][c2 + 1]
             - prefix[r2 + 1][c1]
             + prefix[r1][c1];
    }
}
