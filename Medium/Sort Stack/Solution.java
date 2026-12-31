
import java.util.*;

class Solution {
    public void sortStack(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        // Remove the top element
        int top = st.pop();

        // Sort the remaining stack
        sortStack(st);

        // Insert the removed element in sorted position
        insertSorted(st, top);
    }

    private void insertSorted(Stack<Integer> st, int value) {
        // Stack is empty or top is smaller than current value
        if (st.isEmpty() || st.peek() <= value) {
            st.push(value);
            return;
        }

        // Temporarily remove the top element
        int top = st.pop();

        // Insert current value
        insertSorted(st, value);

        // Restore the removed element
        st.push(top);
    }
}
