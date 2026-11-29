class Solution {
    int search(String pat, String txt) {
        int n = txt.length();
        int m = pat.length();

        int[] patternFreq = new int[26];
        int[] windowFreq = new int[26];

        // Store character frequencies of pattern
        for (int i = 0; i < m; i++) {
            patternFreq[pat.charAt(i) - 'a']++;
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            // Add the current character
            windowFreq[txt.charAt(i) - 'a']++;

            // Remove the character outside the window
            if (i >= m) {
                windowFreq[txt.charAt(i - m) - 'a']--;
            }

            // Compare frequencies when window size becomes m
            if (i >= m - 1 &&
                java.util.Arrays.equals(patternFreq, windowFreq)) {
                count++;
            }
        }

        return count;
    }
}
