
import java.util.*;

class Solution {
    public ArrayList<Integer> sortByFreq(int arr[]) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        // Count frequency of each element
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Convert array into Integer array for custom sorting
        Integer[] nums = new Integer[arr.length];

        for (int i = 0; i < arr.length; i++) {
            nums[i] = arr[i];
        }

        // Sort by decreasing frequency, then increasing value
        Arrays.sort(nums, (a, b) -> {
            int frequencyCompare = Integer.compare(freq.get(b), freq.get(a));

            if (frequencyCompare != 0) {
                return frequencyCompare;
            }

            return Integer.compare(a, b);
        });

        return new ArrayList<>(Arrays.asList(nums));
    }
}
