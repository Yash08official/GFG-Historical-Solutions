
class Solution {

    int index;
    ArrayList<Integer> ans;

    public ArrayList<Integer> leafNodes(int[] preorder) {

        index = 0;
        ans = new ArrayList<>();

        findLeaves(preorder, Long.MIN_VALUE, Long.MAX_VALUE);

        return ans;
    }

    boolean findLeaves(int[] preorder, long min, long max) {

        if (index >= preorder.length) {
            return false;
        }

        int value = preorder[index];

        // Check whether current value belongs to this range
        if (value <= min || value >= max) {
            return false;
        }

        index++;

        // Process left and right subtrees
        boolean left = findLeaves(preorder, min, value);
        boolean right = findLeaves(preorder, value, max);

        // No children means this node is a leaf
        if (!left && !right) {
            ans.add(value);
        }

        return true;
    }
}
