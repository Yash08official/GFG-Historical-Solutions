
import java.util.*;

class Solution {
    public int maxAssignments(int[] start, int[] end) {
        int n = start.length;

        // Store assignments as {start day, end day}
        int[][] assignments = new int[n][2];

        for (int i = 0; i < n; i++) {
            assignments[i][0] = start[i];
            assignments[i][1] = end[i];
        }

        // Sort assignments by starting day
        Arrays.sort(assignments, (a, b) -> Integer.compare(a[0], b[0]));

        // Min Heap stores ending days
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int i = 0;
        int day = 1;
        int count = 0;

        while (i < n || !pq.isEmpty()) {

            // If no assignment is available, jump to the next start day
            if (pq.isEmpty() && i < n && day < assignments[i][0]) {
                day = assignments[i][0];
            }

            // Add all assignments that have started
            while (i < n && assignments[i][0] <= day) {
                pq.add(assignments[i][1]);
                i++;
            }

            // Remove assignments whose deadlines have passed
            while (!pq.isEmpty() && pq.peek() < day) {
                pq.poll();
            }

            // Submit the assignment with the earliest deadline
            if (!pq.isEmpty()) {
                pq.poll();
                count++;
                day++;
            }
        }

        return count;
    }
}
