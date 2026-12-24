
class Solution {
    public boolean sameFreq(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Check without removing any character
        if (isSameFreq(freq)) {
            return true;
        }

        // Try removing one occurrence
        for (int i = 0; i < 26; i++) {
            if (freq[i] == 0) continue;

            freq[i]--;

            if (isSameFreq(freq)) {
                return true;
            }

            freq[i]++;
        }

        return false;
    }

    private boolean isSameFreq(int[] freq) {
        int expected = -1;

        for (int count : freq) {
            if (count == 0) continue;

            if (expected == -1) {
                expected = count;
            } else if (count != expected) {
                return false;
            }
        }

        return true;
    }
}
