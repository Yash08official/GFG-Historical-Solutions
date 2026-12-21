
class Solution {
    public Node insertionSort(Node head) {

        Node dummy = new Node(-1);
        Node curr = head;

        while (curr != null) {

            Node nextNode = curr.next;

            // Find correct insertion position
            Node prev = dummy;

            while (prev.next != null &&
                   prev.next.val <= curr.val) {
                prev = prev.next;
            }

            // Insert current node
            curr.next = prev.next;
            prev.next = curr;

            // Move to next original node
            curr = nextNode;
        }

        return dummy.next;
    }
}
