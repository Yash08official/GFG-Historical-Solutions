
class Solution {
    public int distinct(int[][] mat) {
        int n = mat.length;

        int[] freq = new int[1501];
        int[] seen = new int[1501];

        // Traverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                int num = mat[i][j];

                // Count each element only once per row
                if (seen[num] != i + 1) {
                    freq[num]++;
                    seen[num] = i + 1;
                }
            }
        }

        int count = 0;

        // Count elements present in every row
        for (int i = 1; i <= 1500; i++) {
            if (freq[i] == n) {
                count++;
            }
        }

        return count;
    }
}
