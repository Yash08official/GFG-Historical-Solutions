
class Solution {

    static ArrayList<Node> nodes = new ArrayList<>();

    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        nodes.add(root);
        inorder(root.right);
    }

    static Node buildBalanced(int start, int end) {

        if (start > end) {
            return null;
        }

        int mid = start + (end - start) / 2;

        Node root = nodes.get(mid);

        root.left = buildBalanced(start, mid - 1);
        root.right = buildBalanced(mid + 1, end);

        return root;
    }

    static Node balanceBST(Node root) {

        nodes = new ArrayList<>();

        // Step 1: Store nodes in sorted order
        inorder(root);

        // Step 2: Build a balanced BST
        return buildBalanced(0, nodes.size() - 1);
    }
}
