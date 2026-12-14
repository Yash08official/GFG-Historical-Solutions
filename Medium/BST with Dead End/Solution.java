
class Solution {

    public boolean isDeadEnd(Node root) {
        return check(root, 1, Integer.MAX_VALUE);
    }

    boolean check(Node root, int min, int max) {

        if (root == null) {
            return false;
        }

        // Check whether the current node is a leaf
        if (root.left == null && root.right == null) {
            return min == max;
        }

        boolean left = check(root.left, min, root.data - 1);

        boolean right = check(root.right, root.data + 1, max);

        return left || right;
    }
}
