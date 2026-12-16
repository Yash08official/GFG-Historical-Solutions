
class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        int n = mat.length;
        int m = mat[0].length;

        int low = 0;
        int high = n * m - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int midValue = mat[mid / m][mid % m];

            if (midValue == x) {
                return true;
            }

            int leftValue = mat[low / m][low % m];
            int rightValue = mat[high / m][high % m];

            // Left half is sorted
            if (leftValue <= midValue) {

                if (x >= leftValue && x < midValue) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }

            } 
            // Right half is sorted
            else {

                if (x > midValue && x <= rightValue) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return false;
    }
}
