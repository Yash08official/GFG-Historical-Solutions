
class Solution {
    public Node inPlace(Node root) {
        if (root == null || root.next == null) {
            return root;
        }

        // Step 1: Find the middle
        Node slow = root;
        Node fast = root;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half
        Node second = slow.next;
        slow.next = null;

        Node prev = null;
        while (second != null) {
            Node nextNode = second.next;
            second.next = prev;
            prev = second;
            second = nextNode;
        }

        // Step 3: Merge both halves alternately
        Node first = root;
        second = prev;

        while (second != null) {
            Node firstNext = first.next;
            Node secondNext = second.next;

            first.next = second;
            second.next = firstNext;

            first = firstNext;
            second = secondNext;
        }

        return root;
    }
}
