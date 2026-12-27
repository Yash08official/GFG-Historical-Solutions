
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long d = (long) r - l + 1;

        // Minimum length of the increasing part
        long p = Math.max(2L, (long) n + 1 - d);

        // Length of the decreasing part
        long q = (long) n + 1 - p;

        // Check whether construction is possible
        if (p > d || q > d) {
            return new int[]{-1};
        }

        int[] ans = new int[n];
        int index = 0;

        // Build strictly increasing part
        for (int i = 0; i < p; i++) {
            ans[index++] = (int) (r - p + 1 + i);
        }

        // Build strictly decreasing part
        for (int i = 1; i < q; i++) {
            ans[index++] = r - i;
        }

        return ans;
    }
}
