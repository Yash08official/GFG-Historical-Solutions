
import java.util.*;

class Solution {
    public void reverseStack(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        // Remove the top element
        int top = st.pop();

        // Reverse the remaining stack
        reverseStack(st);

        // Insert the removed element at the bottom
        insertAtBottom(st, top);
    }

    private void insertAtBottom(Stack<Integer> st, int value) {
        if (st.isEmpty()) {
            st.push(value);
            return;
        }

        // Temporarily remove the top element
        int top = st.pop();

        // Insert value at the bottom
        insertAtBottom(st, value);

        // Restore the removed element
        st.push(top);
    }
}
