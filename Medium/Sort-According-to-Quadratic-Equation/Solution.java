
import java.util.*;

class Solution {
    public ArrayList<Integer> sortArray(int[] arr, int A, int B, int C) {
        int n = arr.length;

        ArrayList<Integer> result = new ArrayList<>(
            Collections.nCopies(n, 0)
        );

        int left = 0;
        int right = n - 1;

        int index = (A >= 0) ? n - 1 : 0;

        while (left <= right) {
            long leftValue = (long) A * arr[left] * arr[left]
                           + (long) B * arr[left] + C;

            long rightValue = (long) A * arr[right] * arr[right]
                            + (long) B * arr[right] + C;

            if (A >= 0) {
                if (leftValue >= rightValue) {
                    result.set(index, (int) leftValue);
                    left++;
                } else {
                    result.set(index, (int) rightValue);
                    right--;
                }
                index--;
            } else {
                if (leftValue <= rightValue) {
                    result.set(index, (int) leftValue);
                    left++;
                } else {
                    result.set(index, (int) rightValue);
                    right--;
                }
                index++;
            }
        }

        return result;
    }
}
