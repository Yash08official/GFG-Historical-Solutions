import java.util.*;

class Solution {

    public int exactlyK(int arr[], int k) {

        return countAtMost(arr, k) - countAtMost(arr, k - 1);
    }

    private int countAtMost(int arr[], int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            int num = arr[right];

            map.put(num, map.getOrDefault(num, 0) + 1);

            while (map.size() > k) {

                int leftNum = arr[left];

                map.put(leftNum, map.get(leftNum) - 1);

                if (map.get(leftNum) == 0) {
                    map.remove(leftNum);
                }

                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
