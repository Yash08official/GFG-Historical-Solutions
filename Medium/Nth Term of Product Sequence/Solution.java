
class Solution {
    static final long MOD = 1000000007L;

    public int findNthTerm(int n, int[] arr) {
        int size = 1;

        while (size <= n) {
            size *= 2;
        }

        long[] tree = new long[2 * size];

        // Initialize the first k terms
        for (int i = 0; i < arr.length; i++) {
            tree[size + i] = arr[i] % MOD;
        }

        // Build the segment tree
        for (int i = size - 1; i >= 1; i--) {
            tree[i] = (tree[2 * i] * tree[2 * i + 1]) % MOD;
        }

        // Generate terms from F(k) to F(n)
        for (int i = arr.length; i <= n; i++) {
            int left = i - arr.length;
            int right = i;

            long product = 1;

            // Query product in range [left, right)
            left += size;
            right += size;

            while (left < right) {
                if ((left & 1) == 1) {
                    product = (product * tree[left]) % MOD;
                    left++;
                }

                if ((right & 1) == 1) {
                    right--;
                    product = (product * tree[right]) % MOD;
                }

                left /= 2;
                right /= 2;
            }

            // Store the newly generated term
            int pos = size + i;
            tree[pos] = product;

            // Update ancestors
            pos /= 2;

            while (pos >= 1) {
                tree[pos] = (tree[2 * pos] * tree[2 * pos + 1]) % MOD;
                pos /= 2;
            }
        }

        return (int) tree[size + n];
    }
}
