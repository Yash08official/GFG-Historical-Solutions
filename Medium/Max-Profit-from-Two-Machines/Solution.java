
import java.util.*;

class Solution {
    public int maxProfit(int x, int y, int[] a, int[] b) {
        int n = a.length;

        int[][] tasks = new int[n][3];

        int positiveCount = 0;

        for (int i = 0; i < n; i++) {
            tasks[i][0] = a[i];
            tasks[i][1] = b[i];
            tasks[i][2] = a[i] - b[i];

            if (tasks[i][2] > 0) {
                positiveCount++;
            }
        }

        // Sort by profit difference in descending order
        Arrays.sort(tasks, (p, q) ->
            Integer.compare(q[2], p[2])
        );

        // Minimum tasks A must perform to keep B within capacity
        int minA = n - y;

        // Maximum tasks A should perform
        int countA = Math.max(minA, Math.min(x, positiveCount));

        int totalProfit = 0;

        for (int i = 0; i < n; i++) {
            if (i < countA) {
                totalProfit += tasks[i][0];
            } else {
                totalProfit += tasks[i][1];
            }
        }

        return totalProfit;
    }
}
