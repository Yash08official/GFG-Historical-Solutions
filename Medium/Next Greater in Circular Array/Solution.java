
import java.util.*;

class Solution {
    public ArrayList<Integer> nextGreater(int[] arr) {
        int n = arr.length;

        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        Deque<Integer> stack = new ArrayDeque<>();

        // Traverse the circular array twice
        for (int i = 2 * n - 1; i >= 0; i--) {
            int index = i % n;

            // Remove elements that are not greater
            while (!stack.isEmpty() &&
                   arr[stack.peek()] <= arr[index]) {
                stack.pop();
            }

            // Store answer during the actual traversal
            if (i < n) {
                if (!stack.isEmpty()) {
                    ans[index] = arr[stack.peek()];
                }
            }

            // Push current index
            stack.push(index);
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int num : ans) {
            result.add(num);
        }

        return result;
    }
}
