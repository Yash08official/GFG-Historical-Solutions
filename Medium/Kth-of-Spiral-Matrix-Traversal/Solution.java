
class Solution {
    public int findK(int[][] mat, int k) {
        int n = mat.length;
        int m = mat[0].length;

        int top = 0, bottom = n - 1;
        int left = 0, right = m - 1;

        while (top <= bottom && left <= right) {

            // 1. Traverse top row: left to right
            for (int j = left; j <= right; j++) {
                k--;
                if (k == 0) return mat[top][j];
            }
            top++;

            // 2. Traverse right column: top to bottom
            for (int i = top; i <= bottom; i++) {
                k--;
                if (k == 0) return mat[i][right];
            }
            right--;

            // 3. Traverse bottom row: right to left
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    k--;
                    if (k == 0) return mat[bottom][j];
                }
                bottom--;
            }

            // 4. Traverse left column: bottom to top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    k--;
                    if (k == 0) return mat[i][left];
                }
                left++;
            }
        }

        return -1;
    }
}
