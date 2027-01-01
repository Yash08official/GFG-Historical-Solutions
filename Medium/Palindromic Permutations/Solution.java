
import java.util.*;

class Solution {
    public ArrayList<String> allPalindromes(String s) {
        ArrayList<String> result = new ArrayList<>();

        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Check whether palindrome formation is possible
        int oddCount = 0;
        char middle = '\0';

        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 != 0) {
                oddCount++;
                middle = (char) ('a' + i);
            }
        }

        if (oddCount > 1) {
            return result;
        }

        // Build frequency array for the first half
        int[] halfFreq = new int[26];

        for (int i = 0; i < 26; i++) {
            halfFreq[i] = freq[i] / 2;
        }

        int halfLength = s.length() / 2;

        StringBuilder half = new StringBuilder();

        generate(halfFreq, half, halfLength, middle, result);

        return result;
    }

    private void generate(
            int[] freq,
            StringBuilder half,
            int halfLength,
            char middle,
            ArrayList<String> result) {

        // First half is complete
        if (half.length() == halfLength) {
            String left = half.toString();

            StringBuilder palindrome = new StringBuilder();

            palindrome.append(left);

            if (middle != '\0') {
                palindrome.append(middle);
            }

            // Append reverse of first half
            for (int i = left.length() - 1; i >= 0; i--) {
                palindrome.append(left.charAt(i));
            }

            result.add(palindrome.toString());
            return;
        }

        // Generate permutations in lexicographical order
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                freq[i]--;

                half.append((char) ('a' + i));

                generate(freq, half, halfLength, middle, result);

                // Backtracking
                half.deleteCharAt(half.length() - 1);

                freq[i]++;
            }
        }
    }
}
