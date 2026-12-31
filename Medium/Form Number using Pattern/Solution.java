
import java.util.*;

class Solution {
    String minNumber(String p) {
        Stack<Integer> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        int n = p.length();

        for (int i = 0; i <= n; i++) {
            stack.push(i + 1);

            // Flush stack when we find I or reach the end
            if (i == n || p.charAt(i) == 'I') {
                while (!stack.isEmpty()) {
                    result.append(stack.pop());
                }
            }
        }

        return result.toString();
    }
}
