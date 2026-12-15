
class Solution {
    public int[][] rotateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        int top = 0, bottom = n - 1;
        int left = 0, right = m - 1;

        while (top < bottom && left < right) {

            int prev = mat[top][left];

            // Move left column up
            for (int i = top; i < bottom; i++) {
                int curr = mat[i + 1][left];
                mat[i][left] = curr;
            }

            // Move bottom row left
            for (int j = left; j < right; j++) {
                mat[bottom][j] = mat[bottom][j + 1];
            }

            // Move right column down
            for (int i = bottom; i > top; i--) {
                mat[i][right] = mat[i - 1][right];
            }

            // Move top row right
            for (int j = right; j > left + 1; j--) {
                mat[top][j] = mat[top][j - 1];
            }

            // Place saved top-left element
            mat[top][left + 1] = prev;

            top++;
            bottom--;
            left++;
            right--;
        }

        return mat;
    }
}
