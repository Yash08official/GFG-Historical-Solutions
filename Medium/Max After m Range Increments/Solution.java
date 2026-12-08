
class Solution {
    public int findMax(int n, int[] a, int[] b, int[] k) {

        long[] diff = new long[n + 1];

        // Apply all range increment operations
        for (int i = 0; i < a.length; i++) {

            diff[a[i]] += k[i];
            diff[b[i] + 1] -= k[i];
        }

        long sum = 0;
        long max = 0;

        // Calculate prefix sum and find maximum
        for (int i = 0; i < n; i++) {

            sum += diff[i];

            max = Math.max(max, sum);
        }

        return (int) max;
    }
}
