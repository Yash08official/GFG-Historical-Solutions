
import java.util.*;

class Solution {
    public ArrayList<Integer> diffArray(int[] arr, int[][] opr) {

        int n = arr.length;

        int[] diff = new int[n + 1];

        // Step 1: Apply range updates
        for (int[] operation : opr) {

            int l = operation[0];
            int r = operation[1];
            int v = operation[2];

            diff[l] += v;

            if (r + 1 < n) {
                diff[r + 1] -= v;
            }
        }

        // Step 2: Calculate prefix sum
        int sum = 0;

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            sum += diff[i];

            result.add(arr[i] + sum);
        }

        return result;
    }
}
