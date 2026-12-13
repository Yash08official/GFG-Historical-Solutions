
class Solution {

    int index = 0;

    public Node preToBST(int pre[]) {

        index = 0;

        return buildBST(pre, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    Node buildBST(int pre[], int min, int max) {

        // All elements processed
        if (index >= pre.length) {
            return null;
        }

        int value = pre[index];

        // Current value does not belong to this range
        if (value <= min || value >= max) {
            return null;
        }

        // Create the current node
        Node root = new Node(value);
        index++;

        // Construct left subtree
        root.left = buildBST(pre, min, value);

        // Construct right subtree
        root.right = buildBST(pre, value, max);

        return root;
    }
}
