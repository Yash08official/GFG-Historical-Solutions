
class Solution {
    public Node deleteAllOccurances(Node head, int x) {

        Node dummy = new Node(-1);
        dummy.next = head;

        Node curr = dummy;

        while (curr.next != null) {

            if (curr.next.data == x) {

                // Delete the node
                curr.next = curr.next.next;

            } else {

                curr = curr.next;
            }
        }

        return dummy.next;
    }
}
