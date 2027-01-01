
class Solution {
    public boolean isRepeat(String s) {
        int n = s.length();

        int[] lps = new int[n];

        int len = 0;
        int i = 1;

        // Build LPS array
        while (i < n) {
            if (s.charAt(i) == s.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        int patternLength = n - lps[n - 1];

        return lps[n - 1] > 0 && n % patternLength == 0;
    }
}
