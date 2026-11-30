import java.util.*;

class Solution {
    public int maxDistinctNum(List<Integer> arr, int k) {

        HashSet<Integer> set = new HashSet<>();

        // Count distinct elements
        for (int num : arr) {
            set.add(num);
        }

        int distinct = set.size();

        // Count duplicate occurrences
        int duplicates = arr.size() - distinct;

        // Remove duplicates first
        if (k <= duplicates) {
            return distinct;
        }

        // Remaining removals eliminate distinct elements
        return distinct - (k - duplicates);
    }
}
