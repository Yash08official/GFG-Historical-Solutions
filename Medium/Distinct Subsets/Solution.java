
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> findSubsets(int[] arr) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);

        backtrack(arr, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(
        int[] arr,
        int start,
        ArrayList<Integer> current,
        ArrayList<ArrayList<Integer>> result
    ) {

        // Store the current subset
        result.add(new ArrayList<>(current));

        for (int i = start; i < arr.length; i++) {

            // Skip duplicate elements at the same level
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            // Include current element
            current.add(arr[i]);

            // Explore next elements
            backtrack(arr, i + 1, current, result);

            // Backtracking
            current.remove(current.size() - 1);
        }
    }
}
