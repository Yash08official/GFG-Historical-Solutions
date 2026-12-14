
class Solution {

    public ArrayList<Integer> getKClosest(Node root, int target, int k) {

        // Max heap: farthest value comes first
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            int diffA = Math.abs(a - target);
            int diffB = Math.abs(b - target);

            if (diffA != diffB) {
                return Integer.compare(diffB, diffA);
            }

            return Integer.compare(b, a);
        });

        // Inorder traversal
        Stack<Node> stack = new Stack<>();
        Node curr = root;

        while (curr != null || !stack.isEmpty()) {

            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            curr = stack.pop();

            pq.offer(curr.data);

            if (pq.size() > k) {
                pq.poll();
            }

            curr = curr.right;
        }

        ArrayList<Integer> result = new ArrayList<>();

        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        return result;
    }
}
