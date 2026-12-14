
class Solution {

    // Find target node and its horizontal distance
    Node findTarget(Node root, int target, int[] hd, int distance) {

        if (root == null) {
            return null;
        }

        if (root.data == target) {
            hd[0] = distance;
            return root;
        }

        if (target < root.data) {
            return findTarget(root.left, target, hd, distance - 1);
        }

        return findTarget(root.right, target, hd, distance + 1);
    }

    // Calculate sum of descendants at the target's HD
    int calculateSum(Node root, int currentHD, int targetHD) {

        if (root == null) {
            return 0;
        }

        int sum = 0;

        if (currentHD == targetHD) {
            sum += root.data;
        }

        sum += calculateSum(root.left, currentHD - 1, targetHD);
        sum += calculateSum(root.right, currentHD + 1, targetHD);

        return sum;
    }

    public int verticalSum(Node root, int target) {

        int[] hd = {0};

        Node targetNode = findTarget(root, target, hd, 0);

        // Target does not exist
        if (targetNode == null) {
            return -1;
        }

        // Start from target's children to exclude the target itself
        int sum = 0;

        sum += calculateSum(targetNode.left, hd[0] - 1, hd[0]);
        sum += calculateSum(targetNode.right, hd[0] + 1, hd[0]);

        return sum;
    }
}
