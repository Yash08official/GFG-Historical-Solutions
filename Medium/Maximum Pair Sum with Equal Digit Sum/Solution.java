
import java.util.*;

class Solution {
    public int maxPair(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int maxSum = 0;

        for (int num : arr) {
            int sum = digitSum(num);

            if (map.containsKey(sum)) {
                maxSum = Math.max(maxSum, map.get(sum) + num);
            }

            map.put(sum, Math.max(map.getOrDefault(sum, 0), num));
        }

        return maxSum;
    }

    private int digitSum(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}
