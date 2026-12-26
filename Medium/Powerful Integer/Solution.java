
import java.util.*;

class Solution {
    public int powerfulInteger(int[][] arr, int k) {
        TreeMap<Integer, Integer> events = new TreeMap<>();

        for (int[] interval : arr) {
            int start = interval[0];
            int end = interval[1];

            events.put(start, events.getOrDefault(start, 0) + 1);
            events.put(end + 1, events.getOrDefault(end + 1, 0) - 1);
        }

        // Store sorted events without skipping any coordinates
        ArrayList<Map.Entry<Integer, Integer>> list =
            new ArrayList<>(events.entrySet());

        int active = 0;
        int answer = -1;

        for (int i = 0; i < list.size() - 1; i++) {
            int current = list.get(i).getKey();
            active += list.get(i).getValue();

            int next = list.get(i + 1).getKey();

            if (active >= k) {
                answer = Math.max(answer, next - 1);
            }
        }

        return answer;
    }
}
