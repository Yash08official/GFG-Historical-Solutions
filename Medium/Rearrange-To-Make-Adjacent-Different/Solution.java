
class Solution {
    public boolean canRearrange(String s) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Find maximum frequency
        int maxFreq = 0;

        for (int f : freq) {
            maxFreq = Math.max(maxFreq, f);
        }

        // Check if rearrangement is possible
        return maxFreq <= (s.length() + 1) / 2;
    }
}
