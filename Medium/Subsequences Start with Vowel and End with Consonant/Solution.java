
import java.util.*;

class Solution {
    public ArrayList<String> findSubseq(String s) {
        TreeSet<String> set = new TreeSet<>();

        int n = s.length();

        // Generate all possible subsequences
        for (int mask = 1; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sb.append(s.charAt(i));
                }
            }

            String sub = sb.toString();

            char first = sub.charAt(0);
            char last = sub.charAt(sub.length() - 1);

            // Check starting vowel and ending consonant
            if (isVowel(first) && !isVowel(last)) {
                set.add(sub);
            }
        }

        return new ArrayList<>(set);
    }

    private boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
}
