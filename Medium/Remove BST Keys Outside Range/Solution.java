
class Solution {

    Node removekeys(Node root, int l, int r) {

        if (root == null) {
            return null;
        }

        // Current node is smaller than the range
        if (root.data < l) {
            return removekeys(root.right, l, r);
        }

        // Current node is greater than the range
        if (root.data > r) {
            return removekeys(root.left, l, r);
        }

        // Current node is within the range
        root.left = removekeys(root.left, l, r);
        root.right = removekeys(root.right, l, r);

        return root;
    }
}
