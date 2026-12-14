
class Solution {

    int sum = 0;

    public void transformTree(Node root) {
        sum = 0;
        reverseInorder(root);
    }

    void reverseInorder(Node root) {

        if (root == null) {
            return;
        }

        // Visit greater values first
        reverseInorder(root.right);

        // Store original value
        int original = root.data;

        // Replace with sum of greater values
        root.data = sum;

        // Update running sum
        sum += original;

        // Visit smaller values
        reverseInorder(root.left);
    }
}
