
class Solution {

    public Node delNode(Node root, int x) {

        if (root == null) {
            return null;
        }

        // Search for the node
        if (x < root.data) {
            root.left = delNode(root.left, x);
        }
        else if (x > root.data) {
            root.right = delNode(root.right, x);
        }
        else {

            // Case 1: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 2: No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            Node successor = findMin(root.right);

            root.data = successor.data;

            root.right = delNode(root.right, successor.data);
        }

        return root;
    }

    // Find the smallest node in a subtree
    Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }

        return root;
    }
}
