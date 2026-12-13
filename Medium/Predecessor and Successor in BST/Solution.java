
class Solution {
    public ArrayList<Node> findPreSuc(Node root, int key) {
        Node pre = null;
        Node suc = null;

        Node curr = root;

        while (curr != null) {

            if (curr.data < key) {
                pre = curr;
                curr = curr.right;
            }
            else if (curr.data > key) {
                suc = curr;
                curr = curr.left;
            }
            else {
                // Key found

                // Find predecessor in left subtree
                if (curr.left != null) {
                    Node temp = curr.left;

                    while (temp.right != null) {
                        temp = temp.right;
                    }

                    pre = temp;
                }

                // Find successor in right subtree
                if (curr.right != null) {
                    Node temp = curr.right;

                    while (temp.left != null) {
                        temp = temp.left;
                    }

                    suc = temp;
                }

                break;
            }
        }

        ArrayList<Node> result = new ArrayList<>();
        result.add(pre);
        result.add(suc);

        return result;
    }
}
