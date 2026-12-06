
import java.util.*;

class Solution {
    public int maxCoins(int t, int[] a, int[] b) {

        int n = a.length;

        // Store {plates available, coins per plate}
        int[][] boxes = new int[n][2];

        for (int i = 0; i < n; i++) {
            boxes[i][0] = a[i];
            boxes[i][1] = b[i];
        }

        // Sort by coins per plate in descending order
        Arrays.sort(boxes, (x, y) -> Integer.compare(y[1], x[1]));

        int totalCoins = 0;

        for (int i = 0; i < n && t > 0; i++) {

            int take = Math.min(t, boxes[i][0]);

            totalCoins += take * boxes[i][1];

            t -= take;
        }

        return totalCoins;
    }
}
