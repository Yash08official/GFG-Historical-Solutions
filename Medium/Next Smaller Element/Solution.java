
import java.util.*;

class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        int n = arr.length;

        ArrayList<Integer> result =
            new ArrayList<>(Collections.nCopies(n, -1));

        Deque<Integer> stack = new ArrayDeque<>();

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Remove elements greater than or equal to current
            while (!stack.isEmpty() && stack.peek() >= arr[i]) {
                stack.pop();
            }

            // Find next smaller element
            if (!stack.isEmpty()) {
                result.set(i, stack.peek());
            }

            // Push current element
            stack.push(arr[i]);
        }

        return result;
    }
}
