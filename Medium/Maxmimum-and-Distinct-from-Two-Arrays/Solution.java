
import java.util.*;

class Solution {
    public List<Integer> maximizeArray(int[] a, int[] b) {

        TreeSet<Integer> set = new TreeSet<>(Collections.reverseOrder());

        // Step 1: Store all unique elements from both arrays
        for (int num : a) {
            set.add(num);
        }

        for (int num : b) {
            set.add(num);
        }

        // Step 2: Select the N greatest elements
        HashSet<Integer> selected = new HashSet<>();
        int n = a.length;

        for (int num : set) {
            if (selected.size() == n) {
                break;
            }
            selected.add(num);
        }

        // Step 3: Add selected elements from b first
        List<Integer> result = new ArrayList<>();

        for (int num : b) {
            if (selected.remove(num)) {
                result.add(num);
            }
        }

        // Step 4: Add remaining selected elements from a
        for (int num : a) {
            if (selected.remove(num)) {
                result.add(num);
            }
        }

        return result;
    }
}
