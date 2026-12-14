
class Solution {

    int getCount(Node root, int l, int h) {

        if (root == null) {
            return 0;
        }

        // Current node is smaller than the range
        if (root.data < l) {
            return getCount(root.right, l, h);
        }

        // Current node is greater than the range
        if (root.data > h) {
            return getCount(root.left, l, h);
        }

        // Current node is within the range
        return 1
            + getCount(root.left, l, h)
            + getCount(root.right, l, h);
    }
}
