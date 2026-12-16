
class Solution {
    public List<Integer> reverseSpiral(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        List<Integer> ans = new ArrayList<>();

        int top = 0, bottom = n - 1;
        int left = 0, right = m - 1;

        while (top <= bottom && left <= right) {

            // Traverse left to right
            for (int j = left; j <= right; j++) {
                ans.add(mat[top][j]);
            }
            top++;

            // Traverse top to bottom
            for (int i = top; i <= bottom; i++) {
                ans.add(mat[i][right]);
            }
            right--;

            // Traverse right to left
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    ans.add(mat[bottom][j]);
                }
                bottom--;
            }

            // Traverse bottom to top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ans.add(mat[i][left]);
                }
                left++;
            }
        }

        // Reverse the spiral order
        Collections.reverse(ans);

        return ans;
    }
}
