
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> combinationSum(int n, int k) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        ArrayList<Integer> current = new ArrayList<>();

        generate(1, n, k, current, result);

        return result;
    }

    void generate(
        int start,
        int target,
        int k,
        ArrayList<Integer> current,
        ArrayList<ArrayList<Integer>> result
    ) {

        // Found a valid combination
        if (current.size() == k) {

            if (target == 0) {
                result.add(new ArrayList<>(current));
            }

            return;
        }

        // Try numbers from start to 9
        for (int i = start; i <= 9; i++) {

            if (i > target) {
                break;
            }

            current.add(i);

            // Move to i + 1 to avoid reusing numbers
            generate(i + 1, target - i, k, current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
