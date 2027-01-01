
import java.util.*;

class Solution {
    public List<String> powerSet(String s) {
        List<String> result = new ArrayList<>();

        int n = s.length();

        // Generate all possible subsequences
        for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                // Check whether the current character is selected
                if ((mask & (1 << i)) != 0) {
                    sb.append(s.charAt(i));
                }
            }

            result.add(sb.toString());
        }

        // Sort subsequences lexicographically
        Collections.sort(result);

        return result;
    }
}
