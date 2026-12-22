
class Solution {

    public Node sortLL(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        // Step 1: Find middle
        Node slow = head;
        Node fast = head;
        Node prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Split the list
        prev.next = null;

        // Step 3: Sort both halves
        Node left = sortLL(head);
        Node right = sortLL(slow);

        // Step 4: Merge sorted halves
        return merge(left, right);
    }

    private Node merge(Node left, Node right) {

        Node dummy = new Node(-1);
        Node tail = dummy;

        while (left != null && right != null) {

            if (left.data <= right.data) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }

            tail = tail.next;
        }

        if (left != null) {
            tail.next = left;
        }

        if (right != null) {
            tail.next = right;
        }

        return dummy.next;
    }
}
