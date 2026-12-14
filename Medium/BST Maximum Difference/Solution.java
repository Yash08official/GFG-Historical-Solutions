
class Solution {

    // Find minimum path sum from a node to a leaf
    static int minPathSum(Node root) {

        if (root == null) {
            return Integer.MAX_VALUE;
        }

        // Leaf node
        if (root.left == null && root.right == null) {
            return root.data;
        }

        // Only right child exists
        if (root.left == null) {
            return root.data + minPathSum(root.right);
        }

        // Only left child exists
        if (root.right == null) {
            return root.data + minPathSum(root.left);
        }

        // Both children exist
        return root.data + Math.min(
            minPathSum(root.left),
            minPathSum(root.right)
        );
    }

    public static int maxDifferenceBST(Node root, int target) {

        int ancestorSum = 0;
        Node curr = root;

        // Step 1: Find target and calculate ancestor sum
        while (curr != null && curr.data != target) {

            ancestorSum += curr.data;

            if (target < curr.data) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }

        // Target not found
        if (curr == null) {
            return -1;
        }

        // Step 2: Find minimum descendant path sum
        int minDescendantSum = 0;

        if (curr.left != null && curr.right != null) {
            minDescendantSum = Math.min(
                minPathSum(curr.left),
                minPathSum(curr.right)
            );
        }
        else if (curr.left != null) {
            minDescendantSum = minPathSum(curr.left);
        }
        else if (curr.right != null) {
            minDescendantSum = minPathSum(curr.right);
        }

        return ancestorSum - minDescendantSum;
    }
}
