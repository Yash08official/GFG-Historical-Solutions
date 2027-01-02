
class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();

        int i = 0;
        int n = s.length();

        while (i < n) {

            // Skip extra spaces
            while (i < n && s.charAt(i) == ' ') {
                i++;
            }

            if (i >= n) {
                break;
            }

            // Find the end of the current word
            int j = i;

            while (j < n && s.charAt(j) != ' ') {
                j++;
            }

            // Reverse the current word
            for (int k = j - 1; k >= i; k--) {
                result.append(s.charAt(k));
            }

            // Add a single space between words
            if (j < n) {
                result.append(' ');
            }

            i = j;
        }

        // Remove any trailing space
        if (result.length() > 0 &&
            result.charAt(result.length() - 1) == ' ') {
            result.deleteCharAt(result.length() - 1);
        }

        return result.toString();
    }
}
