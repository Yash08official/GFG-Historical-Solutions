
class Solution {
    public int KOneSubstr(String s, int k) {
        int n = s.length();

        int[] freq = new int[n + 1];

        // Empty prefix contains zero ones
        freq[0] = 1;

        int ones = 0;
        long count = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }

            // Count previous prefixes with (ones - k) ones
            if (ones >= k) {
                count += freq[ones - k];
            }

            // Store the current prefix frequency
            freq[ones]++;
        }

        return (int) count;
    }
}
