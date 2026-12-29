
import java.util.*;

class Solution {
    public List<int[]> maxDisjointInterval(int[][] arr) {
        // Clone the array so the original input is not modified
        int[][] intervals = arr.clone();

        // Sort by ending time
        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        List<int[]> result = new ArrayList<>();

        int lastEnd = Integer.MIN_VALUE;

        for (int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];

            // Select only if intervals do not share a point
            if (start > lastEnd) {
                result.add(interval.clone());
                lastEnd = end;
            }
        }

        return result;
    }
}
