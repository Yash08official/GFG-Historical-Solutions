
import java.util.*;

class Solution {
    public ArrayList<Integer> findMaxGuests(int[] entry, int[] exit) {
        int n = entry.length;

        Arrays.sort(entry);
        Arrays.sort(exit);

        int i = 0, j = 0;
        int guests = 0;
        int maxGuests = 0;
        int maxTime = 0;

        while (i < n && j < n) {
            if (entry[i] <= exit[j]) {
                guests++;

                if (guests > maxGuests) {
                    maxGuests = guests;
                    maxTime = entry[i];
                }

                i++;
            } else {
                guests--;
                j++;
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        result.add(maxGuests);
        result.add(maxTime);

        return result;
    }
}
