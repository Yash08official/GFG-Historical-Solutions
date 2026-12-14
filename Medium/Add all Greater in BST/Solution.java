
class Solution {

    int sum = 0;

    public Node transformTree(Node root) {
        sum = 0;
        reverseInorder(root);
        return root;
    }

    void reverseInorder(Node root) {

        if (root == null) {
            return;
        }

        // Visit greater values first
        reverseInorder(root.right);

        // Add original value to running sum
        sum += root.data;

        // Update current node
        root.data = sum;

        // Visit smaller values
        reverseInorder(root.left);
    }
}
