
class Solution {
    public int countFreq(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int[] lps = new int[m];

        // Build LPS array
        int len = 0;
        int i = 1;

        while (i < m) {
            if (s2.charAt(i) == s2.charAt(len)) {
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

        // Search pattern in text
        int count = 0;
        i = 0;
        int j = 0;

        while (i < n) {
            if (s1.charAt(i) == s2.charAt(j)) {
                i++;
                j++;
            }

            if (j == m) {
                count++;

                // Allow overlapping occurrences
                j = lps[j - 1];
            } else if (i < n && s1.charAt(i) != s2.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return count;
    }
}
