
import java.util.*;

class Solution {

    public static ArrayList<ArrayList<Integer>> permuteDist(int[] arr) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        ArrayList<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[arr.length];

        generate(arr, used, current, result);

        return result;
    }

    static void generate(
        int[] arr,
        boolean[] used,
        ArrayList<Integer> current,
        ArrayList<ArrayList<Integer>> result
    ) {

        // Base case: permutation is complete
        if (current.size() == arr.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try every unused element
        for (int i = 0; i < arr.length; i++) {

            if (!used[i]) {

                // Choose
                current.add(arr[i]);
                used[i] = true;

                // Explore
                generate(arr, used, current, result);

                // Backtrack
                current.remove(current.size() - 1);
                used[i] = false;
            }
        }
    }
}
