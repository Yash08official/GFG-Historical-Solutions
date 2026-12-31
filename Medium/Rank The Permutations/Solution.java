
class Solution {
    public long findRank(String s) {
        int n = s.length();

        long[] fact = new long[n + 1];
        fact[0] = 1;

        // Calculate factorials
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
        }

        boolean[] present = new boolean[26];
        boolean[] used = new boolean[26];

        // Mark characters present in the string
        for (char ch : s.toCharArray()) {
            present[ch - 'a'] = true;
        }

        long rank = 1;

        for (int i = 0; i < n; i++) {
            int current = s.charAt(i) - 'a';
            int smaller = 0;

            // Count only smaller characters present in s
            // that have not been used yet
            for (int j = 0; j < current; j++) {
                if (present[j] && !used[j]) {
                    smaller++;
                }
            }

            rank += (long) smaller * fact[n - i - 1];

            used[current] = true;
        }

        return rank;
    }
}
