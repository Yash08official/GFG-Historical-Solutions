
class Solution {

    int countNodes(Node root) {
        if (root == null) {
            return 0;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    void inorder(Node root, int[] count, int[] median, int target) {
        if (root == null) {
            return;
        }

        inorder(root.left, count, median, target);

        count[0]++;

        if (count[0] == target) {
            median[0] = root.data;
            return;
        }

        inorder(root.right, count, median, target);
    }

    public int findMedian(Node root) {
        int n = countNodes(root);

        int target = (n + 1) / 2;

        int[] count = {0};
        int[] median = {0};

        inorder(root, count, median, target);

        return median[0];
    }
}
