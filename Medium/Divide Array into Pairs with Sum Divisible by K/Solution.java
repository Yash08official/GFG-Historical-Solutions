
class Solution {
    public boolean canPairs(int[] arr, int k) {
        int n = arr.length;

        if (n % 2 != 0) {
            return false;
        }

        int[] freq = new int[k];

        for (int num : arr) {
            freq[num % k]++;
        }

        if (freq[0] % 2 != 0) {
            return false;
        }

        for (int r = 1; r <= k / 2; r++) {
            if (r == k - r) {
                if (freq[r] % 2 != 0) {
                    return false;
                }
            } else {
                if (freq[r] != freq[k - r]) {
                    return false;
                }
            }
        }

        return true;
    }
}
