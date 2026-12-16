
class Solution {
    public ArrayList<Integer> findPeakGrid(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        int left = 0, right = m - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Find maximum element in middle column
            int maxRow = 0;

            for (int i = 1; i < n; i++) {
                if (mat[i][mid] > mat[maxRow][mid]) {
                    maxRow = i;
                }
            }

            int current = mat[maxRow][mid];

            int leftVal = (mid > 0) ? mat[maxRow][mid - 1]
                                    : Integer.MIN_VALUE;

            int rightVal = (mid < m - 1) ? mat[maxRow][mid + 1]
                                         : Integer.MIN_VALUE;

            // Peak found
            if (current >= leftVal && current >= rightVal) {
                ArrayList<Integer> ans = new ArrayList<>();
                ans.add(maxRow);
                ans.add(mid);
                return ans;
            }

            // Search left half
            if (leftVal > current) {
                right = mid - 1;
            } 
            // Search right half
            else {
                left = mid + 1;
            }
        }

        return new ArrayList<>();
    }
}
