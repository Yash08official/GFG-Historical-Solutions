
class Solution {
    public int countStrings(String s) {
        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        long n = s.length();

        // Total possible pairs of positions
        long totalPairs = n * (n - 1) / 2;

        // Remove swaps between equal characters
        for (int count : freq) {
            totalPairs -= (long) count * (count - 1) / 2;
        }

        // Include the original string
        long answer = totalPairs + 1;

        return (int) answer;
    }
}
