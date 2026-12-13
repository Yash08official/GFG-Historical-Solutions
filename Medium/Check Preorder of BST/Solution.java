
import java.util.*;

class Solution {

    public boolean canRepresentBST(List<Integer> arr) {

        Stack<Integer> stack = new Stack<>();

        int root = Integer.MIN_VALUE;

        for (int value : arr) {

            // Value cannot be smaller than the lower bound
            if (value < root) {
                return false;
            }

            // Find the correct ancestor for the right subtree
            while (!stack.isEmpty() && stack.peek() < value) {
                root = stack.pop();
            }

            stack.push(value);
        }

        return true;
    }
}
