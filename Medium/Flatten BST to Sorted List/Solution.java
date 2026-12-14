
class Solution {
    public Node flattenBST(Node root) {

        Stack<Node> stack = new Stack<>();
        Node curr = root;
        Node dummy = new Node(0);
        Node prev = dummy;

        while (curr != null || !stack.isEmpty()) {

            // Go to the leftmost node
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // Process the node
            curr = stack.pop();

            // Save original right child
            Node right = curr.right;

            // Flatten the current node
            curr.left = null;
            prev.right = curr;
            prev = curr;

            // Continue with original right subtree
            curr = right;
        }

        return dummy.right;
    }
}
