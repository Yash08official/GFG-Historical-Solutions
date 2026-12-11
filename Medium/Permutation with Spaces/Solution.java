
import java.util.*;

class Solution {

    public ArrayList<String> permutation(String s) {

        ArrayList<String> result = new ArrayList<>();

        solve(s, 1, String.valueOf(s.charAt(0)), result);

        Collections.sort(result);

        return result;
    }

    private void solve(
        String s,
        int index,
        String current,
        ArrayList<String> result
    ) {

        // Base case
        if (index == s.length()) {
            result.add(current);
            return;
        }

        // Option 1: Add space
        solve(
            s,
            index + 1,
            current + " " + s.charAt(index),
            result
        );

        // Option 2: Do not add space
        solve(
            s,
            index + 1,
            current + s.charAt(index),
            result
        );
    }
}
