
class Solution {
    public int[] pointCounts(int n, int[][] intervals) {

        int[] ans = new int[n];

        // Step 1: Apply difference array updates
        for (int[] interval : intervals) {

            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            ans[l] += count;

            if (r + 1 < n) {
                ans[r + 1] -= count;
            }
        }

        // Step 2: Calculate prefix sum
        for (int i = 1; i < n; i++) {
            ans[i] += ans[i - 1];
        }

        return ans;
    }
}
