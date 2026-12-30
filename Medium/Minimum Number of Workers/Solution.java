
import java.util.*;

class Solution {
    public int minMen(int arr[]) {
        int n = arr.length;

        int[] maxReach = new int[n];
        Arrays.fill(maxReach, -1);

        // Step 1: Calculate intervals
        for (int i = 0; i < n; i++) {
            if (arr[i] == -1) {
                continue;
            }

            int left = Math.max(0, i - arr[i]);
            int right = Math.min(n - 1, i + arr[i]);

            maxReach[left] = Math.max(maxReach[left], right);
        }

        // Step 2: Greedy interval selection
        int covered = -1;
        int farthest = -1;
        int index = 0;
        int count = 0;

        while (covered < n - 1) {

            // Consider all intervals that can extend current coverage
            while (index < n && index <= covered + 1) {
                farthest = Math.max(farthest, maxReach[index]);
                index++;
            }

            // Cannot extend coverage
            if (farthest <= covered) {
                return -1;
            }

            // Select one person
            covered = farthest;
            count++;
        }

        return count;
    }
}
