
import java.util.*;

class Solution {
    public int maxNonOverlapping(ArrayList<ArrayList<Integer>> ranges) {

        // Sort by ending time, then starting time
        Collections.sort(ranges, (a, b) -> {
            if (!a.get(1).equals(b.get(1))) {
                return Integer.compare(a.get(1), b.get(1));
            }

            return Integer.compare(a.get(0), b.get(0));
        });

        int count = 0;
        int lastEnd = -1;

        for (ArrayList<Integer> range : ranges) {

            int start = range.get(0);
            int end = range.get(1);

            if (start >= lastEnd) {
                count++;
                lastEnd = end;
            }
        }

        return count;
    }
}
