
class Solution {

    int maxProduct = 0;

    void dfs(Node root, int product) {

        if (root == null) {
            return;
        }

        product *= root.data;

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {
            maxProduct = Math.max(maxProduct, product);
            return;
        }

        dfs(root.left, product);
        dfs(root.right, product);
    }

    public int maxProduct(Node root) {

        if (root == null) {
            return 1;
        }

        maxProduct = 0;

        dfs(root, 1);

        return maxProduct;
    }
}
