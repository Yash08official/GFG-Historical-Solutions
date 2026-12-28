
import java.util.*;

class Solution {
    public ArrayList<Integer> missingRange(int[] arr, int low, int high) {
        HashSet<Integer> set = new HashSet<>();

        // Store array elements
        for (int num : arr) {
            set.add(num);
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Find missing numbers in the given range
        for (int i = low; i <= high; i++) {
            if (!set.contains(i)) {
                result.add(i);
            }
        }

        return result;
    }
}
