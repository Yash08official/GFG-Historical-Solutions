
class Solution {
    public Node makeUnion(Node head1, Node head2) {

        HashSet<Integer> set = new HashSet<>();

        Node dummy = new Node(-1);
        Node tail = dummy;

        // Process first linked list
        while (head1 != null) {

            if (set.add(head1.data)) {
                tail.next = new Node(head1.data);
                tail = tail.next;
            }

            head1 = head1.next;
        }

        // Process second linked list
        while (head2 != null) {

            if (set.add(head2.data)) {
                tail.next = new Node(head2.data);
                tail = tail.next;
            }

            head2 = head2.next;
        }

        return dummy.next;
    }
}
