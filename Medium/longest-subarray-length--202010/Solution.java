import java.util.*;

class Solution {

    public int longestSubarray(int[] arr) {

        int n = arr.length;

        int[] log = new int[n + 1];

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }

        int levels = log[n] + 1;

        // Sparse table stores indices of maximum elements
        int[][] st = new int[levels][n];

        for (int i = 0; i < n; i++) {
            st[0][i] = i;
        }

        // Build sparse table
        for (int j = 1; j < levels; j++) {

            int len = 1 << j;
            int half = len / 2;

            for (int i = 0; i + len <= n; i++) {

                int a = st[j - 1][i];
                int b = st[j - 1][i + half];

                st[j][i] = arr[a] >= arr[b] ? a : b;
            }
        }

        // Find index of maximum element in any range
        int answer = 0;

        ArrayDeque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{0, n - 1});

        while (!stack.isEmpty()) {

            int[] range = stack.pop();

            int left = range[0];
            int right = range[1];

            if (left > right) {
                continue;
            }

            int len = right - left + 1;

            int j = log[len];

            int a = st[j][left];
            int b = st[j][right - (1 << j) + 1];

            int maxIndex = arr[a] >= arr[b] ? a : b;

            // Entire segment is valid
            if (arr[maxIndex] <= len) {

                answer = Math.max(answer, len);

            } else {

                // Maximum element cannot belong to a valid subarray
                stack.push(new int[]{left, maxIndex - 1});
                stack.push(new int[]{maxIndex + 1, right});
            }
        }

        return answer;
    }
}
