
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> uniquePartitions(int n) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        ArrayList<Integer> current = new ArrayList<>();

        generate(n, n, current, result);

        return result;
    }

    void generate(
        int remaining,
        int max,
        ArrayList<Integer> current,
        ArrayList<ArrayList<Integer>> result
    ) {

        // Complete partition found
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Choose numbers in decreasing order
        for (int i = Math.min(remaining, max); i >= 1; i--) {

            current.add(i);

            generate(
                remaining - i,
                i,
                current,
                result
            );

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
