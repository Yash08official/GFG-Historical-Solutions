
class Solution {
    public ArrayList<Integer> solveQueries(int n, int m, int[][] queries) {
        int[] row = new int[n];
        int[] col = new int[m];

        // Initialize row and column mappings
        for (int i = 0; i < n; i++) {
            row[i] = i;
        }

        for (int j = 0; j < m; j++) {
            col[j] = j;
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int[] q : queries) {
            int type = q[0];
            int a = q[1];
            int b = q[2];

            if (type == 1) {
                // Swap rows
                int temp = row[a];
                row[a] = row[b];
                row[b] = temp;
            } 
            else if (type == 2) {
                // Swap columns
                int temp = col[a];
                col[a] = col[b];
                col[b] = temp;
            } 
            else {
                // Get value at position (a, b)
                int value = row[a] * m + col[b] + 1;
                result.add(value);
            }
        }

        return result;
    }
}
