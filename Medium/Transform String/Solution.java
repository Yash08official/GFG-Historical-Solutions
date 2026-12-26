
class Solution {
    int transform(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return -1;
        }

        int[] freq = new int[256];

        // Check whether both strings contain the same characters
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i)]++;
            freq[s2.charAt(i)]--;
        }

        for (int count : freq) {
            if (count != 0) {
                return -1;
            }
        }

        int i = s1.length() - 1;
        int j = s2.length() - 1;
        int operations = 0;

        // Match characters from right to left
        while (i >= 0) {
            if (s1.charAt(i) == s2.charAt(j)) {
                j--;
            } else {
                operations++;
            }

            i--;
        }

        return operations;
    }
}
