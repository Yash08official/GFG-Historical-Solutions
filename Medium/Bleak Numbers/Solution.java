
class Solution {
    public boolean isBleak(int n) {

        int limit = 0;
        int temp = n;

        // Calculate number of bits
        while (temp > 0) {
            limit++;
            temp >>= 1;
        }

        // Check possible values of x
        for (int x = Math.max(0, n - limit); x < n; x++) {

            if (x + Integer.bitCount(x) == n) {
                return false;
            }
        }

        return true;
    }
}
