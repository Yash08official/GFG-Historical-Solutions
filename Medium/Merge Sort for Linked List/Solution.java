
class Solution {

    public Node mergeSort(Node head) {

        // Base condition
        if (head == null || head.next == null) {
            return head;
        }

        // Find middle node
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Divide into two halves
        Node second = slow.next;
        slow.next = null;

        // Recursively sort both halves
        Node left = mergeSort(head);
        Node right = mergeSort(second);

        // Merge sorted halves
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

        // Attach remaining nodes
        if (left != null) {
            tail.next = left;
        }

        if (right != null) {
            tail.next = right;
        }

        return dummy.next;
    }
}
