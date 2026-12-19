
class Solution {
    public Node mergeResult(Node head1, Node head2) {

        Node result = null;

        while (head1 != null && head2 != null) {

            Node selected;

            if (head1.data <= head2.data) {
                selected = head1;
                head1 = head1.next;
            } else {
                selected = head2;
                head2 = head2.next;
            }

            // Insert at beginning
            selected.next = result;
            result = selected;
        }

        // Process remaining nodes of first list
        while (head1 != null) {
            Node next = head1.next;
            head1.next = result;
            result = head1;
            head1 = next;
        }

        // Process remaining nodes of second list
        while (head2 != null) {
            Node next = head2.next;
            head2.next = result;
            result = head2;
            head2 = next;
        }

        return result;
    }
}
