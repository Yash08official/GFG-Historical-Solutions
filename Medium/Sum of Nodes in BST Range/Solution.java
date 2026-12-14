
class Solution {

    public int nodeSum(Node root, int l, int r) {

        if (root == null) {
            return 0;
        }

        int sum = 0;

        // Current node lies within the range
        if (root.data >= l && root.data <= r) {
            sum += root.data;
        }

        // Explore left subtree only if it can contain valid values
        if (root.data > l) {
            sum += nodeSum(root.left, l, r);
        }

        // Explore right subtree only if it can contain valid values
        if (root.data < r) {
            sum += nodeSum(root.right, l, r);
        }

        return sum;
    }
}
