
class Solution {
    public int countOccurrences(int[][] mat, int x) {
        int n = mat.length;
        int m = mat[0].length;

        int low = 0;
        int high = n * m - 1;

        // Find first occurrence
        int first = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int value = mat[mid / m][mid % m];

            if (value == x) {
                first = mid;
                high = mid - 1;
            } 
            else if (value < x) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        if (first == -1) {
            return 0;
        }

        // Find last occurrence
        low = first;
        high = n * m - 1;

        int last = first;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int value = mat[mid / m][mid % m];

            if (value == x) {
                last = mid;
                low = mid + 1;
            } 
            else if (value < x) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        return last - first + 1;
    }
}
