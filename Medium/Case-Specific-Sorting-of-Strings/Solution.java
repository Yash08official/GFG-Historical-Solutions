
class Solution {
    public static String caseSort(String s) {
        int[] upper = new int[26];
        int[] lower = new int[26];

        // Count uppercase and lowercase characters
        for (char ch : s.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                upper[ch - 'A']++;
            } else {
                lower[ch - 'a']++;
            }
        }

        StringBuilder result = new StringBuilder();

        int i = 0, j = 0;

        // Reconstruct string using original case positions
        for (char ch : s.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                while (upper[i] == 0) {
                    i++;
                }

                result.append((char) ('A' + i));
                upper[i]--;
            } else {
                while (lower[j] == 0) {
                    j++;
                }

                result.append((char) ('a' + j));
                lower[j]--;
            }
        }

        return result.toString();
    }
}
