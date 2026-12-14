
class Solution {

    static class NodeRange {
        Node node;
        long min;
        long max;

        NodeRange(Node node, long min, long max) {
            this.node = node;
            this.min = min;
            this.max = max;
        }
    }

    public Node constructBst(int[] arr) {

        int n = arr.length;

        Node root = new Node(arr[0]);

        Queue<NodeRange> q = new LinkedList<>();
        q.add(new NodeRange(root, Long.MIN_VALUE, Long.MAX_VALUE));

        int i = 1;

        while (i < n && !q.isEmpty()) {

            NodeRange current = q.poll();
            Node node = current.node;

            // Construct left child
            if (i < n && arr[i] > current.min &&
                arr[i] < node.data) {

                node.left = new Node(arr[i]);

                q.add(new NodeRange(
                    node.left, current.min, node.data
                ));

                i++;
            }

            // Construct right child
            if (i < n && arr[i] > node.data &&
                arr[i] < current.max) {

                node.right = new Node(arr[i]);

                q.add(new NodeRange(
                    node.right, node.data, current.max
                ));

                i++;
            }
        }

        return root;
    }
}
