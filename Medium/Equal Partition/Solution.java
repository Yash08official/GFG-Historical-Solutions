
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> equalPartition(int[] arr) {

        int n = arr.length;
        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        int targetSum = totalSum / 2;
        int requiredCount = n / 2;

        int mid = n / 2;

        int firstSize = mid;
        int secondSize = n - mid;

        // Store first-half subsets by element count and sum
        HashMap<Integer, Integer>[] map = new HashMap[firstSize + 1];

        for (int i = 0; i <= firstSize; i++) {
            map[i] = new HashMap<>();
        }

        // Generate all subsets of first half
        for (int mask = 0; mask < (1 << firstSize); mask++) {

            int sum = 0;
            int count = 0;

            for (int i = 0; i < firstSize; i++) {

                if ((mask & (1 << i)) != 0) {
                    sum += arr[i];
                    count++;
                }
            }

            map[count].putIfAbsent(sum, mask);
        }

        // Generate all subsets of second half
        for (int mask = 0; mask < (1 << secondSize); mask++) {

            int sum = 0;
            int count = 0;

            for (int i = 0; i < secondSize; i++) {

                if ((mask & (1 << i)) != 0) {
                    sum += arr[mid + i];
                    count++;
                }
            }

            int remainingCount = requiredCount - count;
            int remainingSum = targetSum - sum;

            if (remainingCount < 0 || remainingCount > firstSize) {
                continue;
            }

            if (map[remainingCount].containsKey(remainingSum)) {

                int firstMask = map[remainingCount].get(remainingSum);

                ArrayList<Integer> subset1 = new ArrayList<>();
                ArrayList<Integer> subset2 = new ArrayList<>();

                // Construct first subset
                for (int i = 0; i < firstSize; i++) {

                    if ((firstMask & (1 << i)) != 0) {
                        subset1.add(arr[i]);
                    }
                }

                for (int i = 0; i < secondSize; i++) {

                    if ((mask & (1 << i)) != 0) {
                        subset1.add(arr[mid + i]);
                    }
                }

                // Construct remaining subset
                boolean[] selected = new boolean[n];

                for (int i = 0; i < firstSize; i++) {
                    if ((firstMask & (1 << i)) != 0) {
                        selected[i] = true;
                    }
                }

                for (int i = 0; i < secondSize; i++) {
                    if ((mask & (1 << i)) != 0) {
                        selected[mid + i] = true;
                    }
                }

                for (int i = 0; i < n; i++) {
                    if (!selected[i]) {
                        subset2.add(arr[i]);
                    }
                }

                ArrayList<ArrayList<Integer>> result = new ArrayList<>();

                result.add(subset1);
                result.add(subset2);

                return result;
            }
        }

        return new ArrayList<>();
    }
}
