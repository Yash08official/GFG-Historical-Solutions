import java.util.*;

class Solution {
    public boolean isHeap(Node root) {

        if (root == null) {
            return true;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        boolean missingChild = false;

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            // Check left child
            if (current.left != null) {

                // Parent must be >= left child
                if (current.data < current.left.data) {
                    return false;
                }

                // A child cannot appear after a missing child
                if (missingChild) {
                    return false;
                }

                queue.add(current.left);

            } else {
                missingChild = true;
            }

            // Check right child
            if (current.right != null) {

                // Parent must be >= right child
                if (current.data < current.right.data) {
                    return false;
                }

                // Right child cannot exist if left child is missing
                if (missingChild) {
                    return false;
                }

                queue.add(current.right);

            } else {
                missingChild = true;
            }
        }

        return true;
    }
}
