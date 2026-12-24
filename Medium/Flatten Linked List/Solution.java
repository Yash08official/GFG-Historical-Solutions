
class Solution {
    public Node flatten(Node head) {

        if (head == null) {
            return null;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.data, b.data)
        );

        // Step 1: Insert all list heads
        Node curr = head;

        while (curr != null) {
            pq.offer(curr);
            curr = curr.next;
        }

        Node dummy = new Node(0);
        Node tail = dummy;

        // Step 2: Extract smallest node
        while (!pq.isEmpty()) {

            Node smallest = pq.poll();

            // Save next node in the bottom list
            Node nextNode = smallest.bottom;

            // Attach smallest node to result
            tail.bottom = smallest;
            tail = smallest;

            // Remove horizontal connection
            tail.next = null;

            // Insert next bottom node into heap
            if (nextNode != null) {
                pq.offer(nextNode);
            }
        }

        tail.bottom = null;

        return dummy.bottom;
    }
}
