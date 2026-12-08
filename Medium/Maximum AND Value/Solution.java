
class Solution {
    public int maxAND(int[] arr) {

        int ans = 0;

        // Check bits from most significant to least significant
        for (int bit = 30; bit >= 0; bit--) {

            int candidate = ans | (1 << bit);

            int count = 0;

            // Count elements containing all candidate bits
            for (int num : arr) {

                if ((num & candidate) == candidate) {
                    count++;
                }
            }

            // At least two elements are required
            if (count >= 2) {
                ans = candidate;
            }
        }

        return ans;
    }
}
