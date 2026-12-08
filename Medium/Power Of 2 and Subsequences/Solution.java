
class Solution {
    public int numberOfSubsequences(int[] arr) {

        long MOD = 1000000007;
        int count = 0;

        // Count only positive powers of 2
        for (int num : arr) {
            if (num > 0 && (num & (num - 1)) == 0) {
                count++;
            }
        }

        // Calculate 2^count modulo MOD
        long ans = 1;
        long base = 2;

        while (count > 0) {

            if ((count & 1) == 1) {
                ans = (ans * base) % MOD;
            }

            base = (base * base) % MOD;
            count >>= 1;
        }

        // Exclude empty subsequence
        return (int) ((ans - 1 + MOD) % MOD);
    }
}
