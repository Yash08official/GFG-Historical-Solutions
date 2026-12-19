
class Solution {
    Node compute(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        // Process the remaining list first
        head.next = compute(head.next);

        // Delete current node if a greater value exists on right
        if (head.data < head.next.data) {
            return head.next;
        }

        return head;
    }
}
