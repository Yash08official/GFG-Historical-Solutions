import java.util.*;

class Solution {
    public int countAllDistinct(int[] arr) {

        int n = arr.length;

        // Count distinct elements in the entire array
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int totalDistinct = set.size();

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int distinct = 0;
        long answer = 0;

        for (int right = 0; right < n; right++) {

            int num = arr[right];

            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) == 1) {
                distinct++;
            }

            while (distinct == totalDistinct) {

                answer += n - right;

                int leftNum = arr[left];

                map.put(leftNum, map.get(leftNum) - 1);

                if (map.get(leftNum) == 0) {
                    distinct--;
                    map.remove(leftNum);
                }

                left++;
            }
        }

        return (int) answer;
    }
}
