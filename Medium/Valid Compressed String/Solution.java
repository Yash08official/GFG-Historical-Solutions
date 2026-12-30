
class Solution {
    public boolean checkCompressed(String s, String t) {
        int i = 0;
        int j = 0;

        while (j < t.length()) {

            // If current character is a digit
            if (t.charAt(j) >= '0' && t.charAt(j) <= '9') {

                long skip = 0;

                // Read the complete sequence of digits
                while (j < t.length() &&
                       t.charAt(j) >= '0' &&
                       t.charAt(j) <= '9') {

                    int digit = t.charAt(j) - '0';

                    skip = skip * 10 + digit;

                    // Cannot skip more characters than remain
                    if (skip > s.length() - i) {
                        return false;
                    }

                    j++;
                }

                // Skip characters in original string
                i += (int) skip;

            } else {
                // Character must match
                if (i >= s.length() || s.charAt(i) != t.charAt(j)) {
                    return false;
                }

                i++;
                j++;
            }
        }

        // Both strings must be completely consumed
        return i == s.length();
    }
}
