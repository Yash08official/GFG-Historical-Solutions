
import java.util.*;

class Solution {
    public ArrayList<Integer> asciirange(String s) {

        int n = s.length();

        int[] first = new int[26];
        int[] last = new int[26];

        Arrays.fill(first, -1);

        // Store first and last occurrences
        for (int i = 0; i < n; i++) {

            int index = s.charAt(i) - 'a';

            if (first[index] == -1) {
                first[index] = i;
            }

            last[index] = i;
        }

        // Build ASCII prefix sum
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + s.charAt(i);
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Calculate sum between first and last occurrence
        for (int i = 0; i < 26; i++) {

            if (first[i] != -1 && first[i] != last[i]) {

                int sum = prefix[last[i]] - prefix[first[i] + 1];

                if (sum != 0) {
                    result.add(sum);
                }
            }
        }

        return result;
    }
}
