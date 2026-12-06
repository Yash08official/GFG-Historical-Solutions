
import java.util.*;

class Solution {
    public int countPairs(int[] a, int[] b) {
        Arrays.sort(b);

        int n = b.length;

        int countOne = 0;
        int countTwo = 0;
        int countThree = 0;
        int countFour = 0;

        for (int num : b) {
            if (num == 1) countOne++;
            else if (num == 2) countTwo++;
            else if (num == 3) countThree++;
            else if (num == 4) countFour++;
        }

        long answer = 0;

        for (int x : a) {
            if (x == 1) {
                continue;
            }

            // Count elements greater than x
            int index = upperBound(b, x);
            int greater = n - index;

            answer += countOne + greater;

            if (x == 2) {
                answer -= countThree + countFour;
            }
            else if (x == 3) {
                answer += countTwo;
            }
        }

        return (int) answer;
    }

    private int upperBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
