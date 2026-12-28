
class Solution {
    public int countPairs(int[] arr, int k) {
        int[] freq = new int[k];

        // Count frequency of each remainder
        for (int num : arr) {
            freq[num % k]++;
        }

        long count = 0;

        // Count pairs having the same remainder
        for (int i = 0; i < k; i++) {
            count += (long) freq[i] * (freq[i] - 1) / 2;
        }

        return (int) count;
    }
}
