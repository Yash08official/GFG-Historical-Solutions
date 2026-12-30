
class Solution {
    public boolean validgroup(int[] arr, int k) {
        int n = arr.length;

        if (n % k != 0) {
            return false;
        }

        int max = 0;

        for (int num : arr) {
            max = Math.max(max, num);
        }

        int[] freq = new int[max + 1];
        int[] started = new int[max + 1];

        // Count frequencies
        for (int num : arr) {
            freq[num]++;
        }

        long active = 0;

        // Process numbers in increasing order
        for (int i = 0; i <= max; i++) {

            // Groups started k positions earlier are completed
            if (i >= k) {
                active -= started[i - k];
            }

            // Check whether enough occurrences are available
            if (freq[i] < active) {
                return false;
            }

            // Remaining occurrences must start new groups
            int newGroups = (int) (freq[i] - active);

            if (newGroups > 0) {

                // New groups must have k consecutive values
                if (i + k - 1 > max) {
                    return false;
                }

                started[i] = newGroups;
                active += newGroups;
            }
        }

        return true;
    }
}
