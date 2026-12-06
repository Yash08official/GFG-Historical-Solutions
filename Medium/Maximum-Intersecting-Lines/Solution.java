
import java.util.*;

class Solution {
    public int maxIntersections(int[][] lines) {
        int n = lines.length;

        int[] start = new int[n];
        int[] end = new int[n];

        for (int i = 0; i < n; i++) {
            start[i] = lines[i][0];
            end[i] = lines[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int i = 0, j = 0;
        int current = 0;
        int max = 0;

        while (i < n) {
            if (start[i] <= end[j]) {
                current++;
                max = Math.max(max, current);
                i++;
            } else {
                current--;
                j++;
            }
        }

        return max;
    }
}
