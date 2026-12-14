
class Solution {

    public static int maxPathSum(Node root) {

        if (root == null) {
            return Integer.MIN_VALUE;
        }

        // Leaf node
        if (root.left == null && root.right == null) {
            return root.data;
        }

        int leftSum = maxPathSum(root.left);
        int rightSum = maxPathSum(root.right);

        return root.data + Math.max(leftSum, rightSum);
    }
}
