
class Solution {
    public int findTarget(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check the middle element
            if (arr[mid] == target) {
                return mid;
            }

            // Check the previous element
            if (mid > low && arr[mid - 1] == target) {
                return mid - 1;
            }

            // Check the next element
            if (mid < high && arr[mid + 1] == target) {
                return mid + 1;
            }

            // Search in the left half
            if (target < arr[mid]) {
                high = mid - 2;
            }
            // Search in the right half
            else {
                low = mid + 2;
            }
        }

        return -1;
    }
}
