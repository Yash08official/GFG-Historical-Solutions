
import java.util.*;

class Solution {
    public String frequencySort(String s) {

        int[] freq = new int[256];

        // Step 1: Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }

        // Step 2: Store unique characters
        List<Character> chars = new ArrayList<>();

        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                chars.add((char) i);
            }
        }

        // Step 3: Sort by frequency, then lexicographically
        Collections.sort(chars, (a, b) -> {
            if (freq[a] != freq[b]) {
                return Integer.compare(freq[a], freq[b]);
            }

            return Character.compare(a, b);
        });

        // Step 4: Build the result
        StringBuilder result = new StringBuilder();

        for (char ch : chars) {
            for (int i = 0; i < freq[ch]; i++) {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
