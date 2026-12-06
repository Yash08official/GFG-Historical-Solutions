
import java.util.*;

class Solution {
    public List<Integer> rearrange(int[] arr) {

        int[] nums = arr.clone();
        Arrays.sort(nums);

        List<Integer> result = new ArrayList<>();

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            // Place largest remaining element at even index
            result.add(nums[right]);
            right--;

            // Place smallest remaining element at odd index
            if (left <= right) {
                result.add(nums[left]);
                left++;
            }
        }

        return result;
    }
}
