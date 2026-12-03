
import java.util.*;

class Solution {
    public int minMeetingRooms(int[] start, int[] end) {

        int n = start.length;

        // Store meetings as {start, end}
        int[][] meetings = new int[n][2];

        for (int i = 0; i < n; i++) {
            meetings[i][0] = start[i];
            meetings[i][1] = end[i];
        }

        // Sort meetings by starting time
        Arrays.sort(meetings, (a, b) -> 
            Integer.compare(a[0], b[0])
        );

        // Min Heap stores ending times
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int maxRooms = 0;

        for (int i = 0; i < n; i++) {

            int meetingStart = meetings[i][0];
            int meetingEnd = meetings[i][1];

            // Reuse room if a meeting has already ended
            if (!pq.isEmpty() && pq.peek() <= meetingStart) {
                pq.poll();
            }

            // Allocate room for current meeting
            pq.add(meetingEnd);

            maxRooms = Math.max(maxRooms, pq.size());
        }

        return maxRooms;
    }
}
