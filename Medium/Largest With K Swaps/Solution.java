
class Solution {

    private String maxNum;

    public String findMaximumNum(String s, int k) {
        maxNum = s;

        char[] arr = s.toCharArray();

        solve(arr, k, 0);

        return maxNum;
    }

    private void solve(char[] arr, int k, int index) {

        // Update maximum number found so far
        String current = new String(arr);

        if (current.compareTo(maxNum) > 0) {
            maxNum = current;
        }

        // No swaps left or all positions processed
        if (k == 0 || index == arr.length) {
            return;
        }

        // Find maximum digit from current index onwards
        char maxDigit = arr[index];

        for (int i = index + 1; i < arr.length; i++) {
            if (arr[i] > maxDigit) {
                maxDigit = arr[i];
            }
        }

        // If current digit is already maximum, move ahead
        if (maxDigit == arr[index]) {
            solve(arr, k, index + 1);
            return;
        }

        // Try swapping with every occurrence of maximum digit
        for (int i = index + 1; i < arr.length; i++) {

            if (arr[i] == maxDigit) {

                // Swap
                swap(arr, index, i);

                // Explore with one less swap
                solve(arr, k - 1, index + 1);

                // Backtrack
                swap(arr, index, i);
            }
        }
    }

    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
