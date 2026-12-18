
class Solution {
    public List<Integer> matrixDiagonally(int[][] mat) {
        int n = mat.length;
        List<Integer> ans = new ArrayList<>();

        for (int d = 0; d <= 2 * (n - 1); d++) {

            int row, col;

            if (d % 2 == 0) {
                row = Math.min(d, n - 1);
                col = d - row;

                while (row >= 0 && col < n) {
                    ans.add(mat[row][col]);
                    row--;
                    col++;
                }
            } else {
                row = d - Math.min(d, n - 1);
                col = Math.min(d, n - 1);

                while (row < n && col >= 0) {
                    ans.add(mat[row][col]);
                    row++;
                    col--;
                }
            }
        }

        return ans;
    }
}
