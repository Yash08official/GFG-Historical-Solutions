
class Solution {
    public int countKdivPairs(int[] arr, int k) {
        int[] freq = new int[k];

        // Count frequencies of remainders
        for (int num : arr) {
            freq[num % k]++;
        }

        long count = 0;

        // Pairs with remainder 0
        count += (long) freq[0] * (freq[0] - 1) / 2;

        // Pairs with complementary remainders
        for (int r = 1; r < k - r; r++) {
            count += (long) freq[r] * freq[k - r];
        }

        // Pairs where both remainders are k / 2
        if (k % 2 == 0) {
            count += (long) freq[k / 2] * (freq[k / 2] - 1) / 2;
        }

        return (int) count;
    }
}
