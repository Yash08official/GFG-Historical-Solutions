
import java.util.*;

class Solution {

    public ArrayList<Integer> reachableCount(
            int[] heights, int[] jumps, int[] queries) {

        int n = heights.length;

        // Step 1: Find next greater element on the right
        int[] nextGreater = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!stack.isEmpty() &&
                   heights[stack.peek()] <= heights[i]) {
                stack.pop();
            }

            // If no greater tower exists, stay at current tower
            nextGreater[i] = stack.isEmpty() ? i : stack.peek();

            stack.push(i);
        }

        // Step 2: Build binary lifting table
        int LOG = 1;

        while ((1 << LOG) <= n) {
            LOG++;
        }

        int[][] up = new int[LOG][n];

        for (int i = 0; i < n; i++) {
            up[0][i] = nextGreater[i];
        }

        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                up[j][i] = up[j - 1][up[j - 1][i]];
            }
        }

        // Step 3: Find final reachable height for each person
        int[] reachableHeights = new int[n];

        for (int i = 0; i < n; i++) {

            int current = i;
            int steps = jumps[i];
            int bit = 0;

            while (steps > 0) {

                if ((steps & 1) == 1) {
                    current = up[bit][current];
                }

                steps >>= 1;
                bit++;
            }

            reachableHeights[i] = heights[current];
        }

        // Sort reachable heights for answering queries
        Arrays.sort(reachableHeights);

        ArrayList<Integer> result = new ArrayList<>();

        for (int q : queries) {
            int index = lowerBound(reachableHeights, q);

            result.add(n - index);
        }

        return result;
    }

    // First index whose value is >= target
    private int lowerBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}
