
import java.util.*;

class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;
        int left = 0;
        int right = n - 1;

        long totalTime = 0;

        while (right - left + 1 > 3) {
            int a = times[left];
            int b = times[left + 1];
            int y = times[right - 1];
            int z = times[right];

            // Strategy 1
            long option1 = (long) a + 2L * b + z;

            // Strategy 2
            long option2 = 2L * a + y + z;

            totalTime += Math.min(option1, option2);

            // Two slowest people have crossed
            right -= 2;
        }

        // Handle remaining people
        int remaining = right - left + 1;

        if (remaining == 3) {
            totalTime += (long) times[left]
                       + times[left + 1]
                       + times[left + 2];
        } else if (remaining == 2) {
            totalTime += times[left + 1];
        } else if (remaining == 1) {
            totalTime += times[left];
        }

        return (int) totalTime;
    }
}
