
import java.util.*;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        int[] leftMin = new int[n];
        int[] rightMin = new int[n];

        Stack<Integer> st = new Stack<>();

        // Previous greater or equal element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }

            leftMax[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next strictly greater element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            rightMax[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        st.clear();

        // Previous smaller or equal element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            leftMin[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next strictly smaller element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            rightMin[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long maxSum = 0;
        long minSum = 0;

        // Calculate contribution of every element
        for (int i = 0; i < n; i++) {
            long maxCount =
                (long) (i - leftMax[i]) * (rightMax[i] - i);

            long minCount =
                (long) (i - leftMin[i]) * (rightMin[i] - i);

            maxSum += (long) arr[i] * maxCount;
            minSum += (long) arr[i] * minCount;
        }

        return (int) (maxSum - minSum);
    }
}
