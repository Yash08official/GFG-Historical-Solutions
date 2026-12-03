
import java.util.*;

class Solution {

    public static void convertToMaxHeap(Node root) {

        ArrayList<Integer> values = new ArrayList<>();
        Stack<Node> stack = new Stack<>();

        // Step 1: Inorder traversal - collect sorted values
        Node current = root;

        while (current != null || !stack.isEmpty()) {

            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            values.add(current.data);

            current = current.right;
        }

        // Step 2: Postorder traversal - assign sorted values
        stack.clear();

        current = root;
        Node lastVisited = null;
        int index = 0;

        while (current != null || !stack.isEmpty()) {

            if (current != null) {
                stack.push(current);
                current = current.left;
            } 
            else {
                Node peekNode = stack.peek();

                if (peekNode.right != null &&
                    lastVisited != peekNode.right) {

                    current = peekNode.right;

                } 
                else {
                    peekNode.data = values.get(index++);

                    lastVisited = stack.pop();
                }
            }
        }
    }
}
